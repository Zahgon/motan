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
package com.weibo.api.motan.transport;

import com.weibo.api.motan.common.ChannelState;
import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.core.DefaultThreadFactory;
import com.weibo.api.motan.core.StandardThreadExecutor;
import com.weibo.api.motan.exception.MotanServiceException;
import com.weibo.api.motan.rpc.URL;
import com.weibo.api.motan.util.LoggerUtil;
import org.apache.commons.pool.BasePoolableObjectFactory;
import org.apache.commons.pool.PoolableObjectFactory;
import org.apache.commons.pool.impl.GenericObjectPool;
import java.util.concurrent.ThreadPoolExecutor;

/**
 * @author maijunsheng
 * @version 创建时间：2013-6-14
 */
public abstract class AbstractPoolClient extends AbstractClient {

    private static ThreadPoolExecutor executor = new StandardThreadExecutor(1, 300, 20000, new DefaultThreadFactory("AbstractPoolClient-initPool-", true));

    //默认链接空闲时间
    protected static long defaultMinEvictableIdleTimeMillis = (long) 1000 * 60 * 60;

    //
    protected static long defaultSoftMinEvictableIdleTimeMillis = (long) 1000 * 60 * 10;

    //默认回收周期
    protected static long defaultTimeBetweenEvictionRunsMillis = (long) 1000 * 60 * 10;

    protected GenericObjectPool pool;

    protected GenericObjectPool.Config poolConfig;

    protected PoolableObjectFactory factory;

    public AbstractPoolClient(URL url) {
        super(url);
    }

    protected void initPool() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void initConnection(boolean async) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void createConnections() {
        for (int i = 0; i < poolConfig.minIdle; i++) {
            try {
                pool.addObject();
                // if any channel is successfully created, the ALIVE status will be set
                state = ChannelState.ALIVE;
            } catch (Exception e) {
                LoggerUtil.error("NettyClient init pool create connect Error: url=" + url.getUri(), e);
            }
        }
        if (state == ChannelState.UNINIT) {
            // set state to UNALIVE, so that the heartbeat can be triggered if failed to create connections.
            state = ChannelState.UNALIVE;
        }
    }

    protected abstract BasePoolableObjectFactory createChannelFactory();

    protected Channel borrowObject() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void invalidateObject(Channel nettyChannel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void returnObject(Channel channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
