/*
 * Copyright 2009-2016 Weibo, Inc.
 * 
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except
 * in compliance with the License. You may obtain a copy of the License at
 * 
 * http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software distributed under the License
 * is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express
 * or implied. See the License for the specific language governing permissions and limitations under
 * the License.
 */
package com.weibo.api.motan.protocol.grpc.http;

import io.grpc.MethodDescriptor.Marshaller;
import io.grpc.protobuf.ProtoUtils;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandler.Sharable;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.codec.http.DefaultFullHttpResponse;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpUtil;
import io.netty.handler.codec.http.HttpVersion;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import org.apache.commons.lang3.StringUtils;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.protobuf.Message;
import com.weibo.api.motan.common.MotanConstants;
import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.exception.MotanServiceException;
import com.weibo.api.motan.rpc.DefaultRequest;
import com.weibo.api.motan.rpc.Provider;
import com.weibo.api.motan.rpc.Response;
import com.weibo.api.motan.rpc.URL;
import com.weibo.api.motan.util.LoggerUtil;
import com.weibo.api.motan.util.MotanSwitcherUtil;
import com.weibo.api.motan.util.NetUtils;
import com.weibo.api.motan.util.ReflectUtil;

/**
 * @Description http request handler for netty4
 * @author zhanglei
 * @date 2016-5-31
 */
@Sharable
public class NettyHttpRequestHandler extends SimpleChannelInboundHandler<FullHttpRequest> {

    public static final String BAD_REQUEST = "/bad-request";

    public static final String ROOT_PATH = "/";

    public static final String STATUS_PATH = "/rpcstatus";

    private ExecutorService executor;

    protected String swictherName = MotanConstants.REGISTRY_HEARTBEAT_SWITCHER;

    @SuppressWarnings("rawtypes")
    protected ConcurrentHashMap<String, Provider> providerMap = new ConcurrentHashMap<String, Provider>();

    protected ConcurrentHashMap<String, MethodInfo> methodDescMap = new ConcurrentHashMap<String, MethodInfo>();

    public NettyHttpRequestHandler(ExecutorService executor) {
        this.executor = executor;
    }

    @Override
    protected void channelRead0(final ChannelHandlerContext ctx, final FullHttpRequest httpRequest) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    public void addProvider(Provider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeProvider(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    protected void processHttpRequest(ChannelHandlerContext ctx, FullHttpRequest httpRequest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected DefaultRequest buildRpcRequest(FullHttpRequest httpRequest) throws UnsupportedEncodingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addAttachment(DefaultRequest rpcRequest, HttpHeaders headers) {
        for (Entry<String, String> h : headers) {
            // TODO remove unuse header
            rpcRequest.setAttachment(h.getKey(), h.getValue());
        }
    }

    // donot support param with same name
    private void addParams(Map<String, String> params, String paramStr) throws UnsupportedEncodingException {
        String[] tempArray = paramStr.split("&");
        for (String str : tempArray) {
            String[] param = str.split("=");
            if (param.length == 2) {
                params.put(param[0], URLDecoder.decode(param[1], "UTF-8"));
            }
        }
    }

    protected Object[] parseArguments(String params, MethodInfo methodInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    private Object parsePB(String json, Message pbMessage) throws Exception {
        Marshaller marshaller = ProtoUtils.jsonMarshaller(pbMessage);
        InputStream is = new ByteArrayInputStream(json.getBytes("UTF-8"));
        return marshaller.parse(is);
    }

    @SuppressWarnings({ "rawtypes", "unchecked" })
    protected FullHttpResponse buildHttpResponse(Response response, boolean keepAlive) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void sendResponse(ChannelHandlerContext ctx, FullHttpResponse httpResponse) {
        boolean close = false;
        try {
            ctx.write(httpResponse);
            ctx.flush();
        } catch (Exception e) {
            LoggerUtil.error("NettyHttpHandler write response fail.", e);
            close = true;
        } finally {
            // close connection
            if (close || httpResponse == null || !HttpHeaderValues.KEEP_ALIVE.equals(httpResponse.headers().get(HttpHeaderNames.CONNECTION))) {
                ctx.close();
            }
        }
    }

    protected FullHttpResponse buildErrorResponse(String errMsg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected FullHttpResponse buildDefaultResponse(String msg, HttpResponseStatus status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isSwitchOpen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class MethodInfo {

        static final String DUPLICATION = "DUP_METHOD";

        public static MethodInfo DUP_METHOD = new MethodInfo(DUPLICATION, null, null);

        private String methodName;

        private String methodDesc;

        private Method method;

        public MethodInfo(String methodName, String methodDesc, Method method) {
            super();
            this.methodName = methodName;
            this.methodDesc = methodDesc;
            this.method = method;
        }

        public String getMethodName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getMethodDesc() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Method getMethod() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isDuplicate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
