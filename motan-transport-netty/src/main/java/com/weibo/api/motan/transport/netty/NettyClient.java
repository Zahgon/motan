/*
 *  Copyright 2009-2016 Weibo, Inc.
 *
 *    Licensed under the Apache License, Version 2.0 (the "License");
 *    you may not use this file except in compliance with the License.
 *    You may obtain a copy of the License at
 *
 *        http://www.apache.org/licenses/LICENSE-2.0
 *
 *    Unless required by applicable law or agreed to in writing, software
 *    distributed under the License is distributed on an "AS IS" BASIS,
 *    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *    See the License for the specific language governing permissions and
 *    limitations under the License.
 */
package com.weibo.api.motan.transport.netty;

import com.weibo.api.motan.common.ChannelState;
import com.weibo.api.motan.common.MotanConstants;
import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.core.DefaultThreadFactory;
import com.weibo.api.motan.exception.MotanAbstractException;
import com.weibo.api.motan.exception.MotanErrorMsgConstant;
import com.weibo.api.motan.exception.MotanFrameworkException;
import com.weibo.api.motan.exception.MotanServiceException;
import com.weibo.api.motan.rpc.*;
import com.weibo.api.motan.runtime.RuntimeInfoKeys;
import com.weibo.api.motan.transport.AbstractPoolClient;
import com.weibo.api.motan.transport.Channel;
import com.weibo.api.motan.transport.TransportException;
import com.weibo.api.motan.util.LoggerUtil;
import com.weibo.api.motan.util.MotanFrameworkUtil;
import com.weibo.api.motan.util.StatisticCallback;
import com.weibo.api.motan.util.StatsUtil;
import org.apache.commons.pool.BasePoolableObjectFactory;
import org.jboss.netty.bootstrap.ClientBootstrap;
import org.jboss.netty.channel.ChannelFactory;
import org.jboss.netty.channel.ChannelPipeline;
import org.jboss.netty.channel.Channels;
import org.jboss.netty.channel.socket.nio.NioClientSocketChannelFactory;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;

/**
 * <pre>
 * 		netty client 相关
 * 			1)  timeout 设置 （connect timeout，so timeout, application timeout）
 * 			2） 线程池设置
 *  		3） 最大连接池设置
 * 			4） 最大消息队列设置 (netty channel内部: writeQueue)
 * 			5） 最大返回数据包设置
 * 			6） RPC 的测试的时候，需要非常关注 OOM的问题
 * </pre>
 *
 * @author maijunsheng
 * @version 创建时间：2013-5-31
 */
public class NettyClient extends AbstractPoolClient implements StatisticCallback {

    //这里采用默认的CPU数*2
    private static final ChannelFactory channelFactory = new NioClientSocketChannelFactory(Executors.newCachedThreadPool(new DefaultThreadFactory("nettyClientBoss", true)), Executors.newCachedThreadPool(new DefaultThreadFactory("nettyClientWorker", true)));

    // 回收过期任务
    private static ScheduledExecutorService scheduledExecutor = Executors.newScheduledThreadPool(4);

    // 异步的request，需要注册callback future
    // 触发remove的操作有： 1) service的返回结果处理。 2) timeout thread cancel
    protected ConcurrentMap<Long, ResponseFuture> callbackMap = new ConcurrentHashMap<>();

    private ScheduledFuture<?> timeMonitorFuture;

    // 连续失败次数
    private AtomicLong errorCount = new AtomicLong(0);

    private int fusingThreshold;

    // Whether force closed. For example encounter the 'provider not exist' exception
    volatile boolean forceClosed = false;

    private ClientBootstrap bootstrap;

    public NettyClient(URL url) {
        super(url);
        fusingThreshold = url.getIntParameter(URLParamType.fusingThreshold.getName(), URLParamType.fusingThreshold.getIntValue());
        timeMonitorFuture = scheduledExecutor.scheduleWithFixedDelay(new TimeoutMonitor("timeout_monitor_" + url.getHost() + "_" + url.getPort()), MotanConstants.NETTY_TIMEOUT_TIMER_PERIOD, MotanConstants.NETTY_TIMEOUT_TIMER_PERIOD, TimeUnit.MILLISECONDS);
    }

    @Override
    public Response request(Request request) throws TransportException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void heartbeat(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 请求remote service
     * <p>
     * <pre>
     * 		1)  get connection from pool
     * 		2)  async request
     * 		3)  return connection to pool
     * 		4)  check if async return response, true: return ResponseFuture;  false: return result
     * </pre>
     *
     * @param request the rpc request
     * @param async   Whether to request asynchronously
     * @return rpc response
     */
    private Response request(Request request, boolean async) {
        Channel channel = null;
        Response response;
        try {
            // return channel or throw exception(timeout or connection_fail)
            channel = borrowObject();
            MotanFrameworkUtil.logEvent(request, MotanConstants.TRACE_CONNECTION);
            if (channel == null) {
                LoggerUtil.error("NettyClient borrowObject null: url=" + url.getUri() + " " + MotanFrameworkUtil.toString(request));
                return null;
            }
            // async request
            response = channel.request(request);
            // return channel to pool
            returnObject(channel);
        } catch (Exception e) {
            if (channel == null) {
                // accelerate fusing when getting channel fails
                incrErrorCount(2, false);
            }
            //TODO 对特定的异常回收channel
            invalidateObject(channel);
            if (e instanceof MotanAbstractException) {
                throw (MotanAbstractException) e;
            } else {
                throw new MotanServiceException("NettyClient request Error: url=" + url.getUri() + " " + MotanFrameworkUtil.toString(request), e);
            }
        }
        // async or sync result
        response = asyncResponse(response, async);
        return response;
    }

    /**
     * 如果async是false，那么同步获取response的数据
     *
     * @param response rpc response.
     * @param async    whether it is an asynchronous request
     * @return rpc response
     */
    private Response asyncResponse(Response response, boolean async) {
        if (async || !(response instanceof ResponseFuture)) {
            return response;
        }
        RpcContext.getContext().setResponse(response);
        return new DefaultResponse(response);
    }

    @Override
    public synchronized boolean open() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 初始化 netty clientBootstrap
     */
    private void initClientBootstrap() {
        bootstrap = new ClientBootstrap(channelFactory);
        bootstrap.setOption("keepAlive", true);
        bootstrap.setOption("tcpNoDelay", true);
        // 实际上，极端情况下，connectTimeout会达到500ms，因为netty nio的实现中，是依赖BossThread来控制超时，
        // 如果为了严格意义的timeout，那么需要应用端进行控制。
        int timeout = getUrl().getIntParameter(URLParamType.connectTimeout.getName(), URLParamType.connectTimeout.getIntValue());
        if (timeout <= 0) {
            throw new MotanFrameworkException("NettyClient init Error: timeout(" + timeout + ") <= 0 is forbid.", MotanErrorMsgConstant.FRAMEWORK_INIT_ERROR);
        }
        bootstrap.setOption("connectTimeoutMillis", timeout);
        // 最大响应包限制
        final int maxContentLength = url.getIntParameter(URLParamType.maxContentLength.getName(), URLParamType.maxContentLength.getIntValue());
        bootstrap.setPipelineFactory(() -> {
            final ChannelPipeline pipeline = Channels.pipeline();
            pipeline.addLast("decoder", new NettyDecoder(codec, NettyClient.this, maxContentLength));
            pipeline.addLast("encoder", new NettyEncoder(codec, NettyClient.this));
            pipeline.addLast("handler", new NettyChannelHandler(NettyClient.this, (channel, message) -> {
                Response response = (Response) message;
                ResponseFuture responseFuture = NettyClient.this.removeCallback(response.getRequestId());
                if (responseFuture == null) {
                    LoggerUtil.warn("NettyClient has response from server, but responseFuture not exist,  requestId={}", response.getRequestId());
                    return null;
                }
                if (response.getException() != null) {
                    responseFuture.onFailure(response);
                } else {
                    responseFuture.onSuccess(response);
                }
                return null;
            }));
            return pipeline;
        });
    }

    @Override
    public synchronized void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void close(int timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void cleanup() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isClosed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAvailable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public URL getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected BasePoolableObjectFactory createChannelFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void incrErrorCount(Exception e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isProviderNotExistException(Exception e) {
        if (e instanceof MotanServiceException) {
            MotanServiceException mse = (MotanServiceException) e;
            return mse.getErrorCode() == MotanErrorMsgConstant.PROVIDER_NOT_EXIST.getErrorCode() && mse.getOriginMessage() != null && mse.getOriginMessage().contains(MotanErrorMsgConstant.PROVIDER_NOT_EXIST_EXCEPTION_PREFIX);
        }
        return false;
    }

    void incrErrorCount(int delta, boolean forceClose) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void resetErrorCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void registerCallback(long requestId, ResponseFuture nettyResponseFuture) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String statisticCallback() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResponseFuture removeCallback(long requestId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClientBootstrap getBootstrap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 回收超时任务
     *
     * @author maijunsheng
     */
    class TimeoutMonitor implements Runnable {

        private String name;

        public TimeoutMonitor(String name) {
            this.name = name;
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Override
    public Map<String, Object> getRuntimeInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
