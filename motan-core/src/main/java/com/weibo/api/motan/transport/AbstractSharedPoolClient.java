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
import com.weibo.api.motan.util.CollectionUtil;
import com.weibo.api.motan.util.LoggerUtil;
import com.weibo.api.motan.util.MathUtil;
import java.util.ArrayList;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author sunnights
 */
public abstract class AbstractSharedPoolClient extends AbstractClient {

    private static final ThreadPoolExecutor EXECUTOR = new StandardThreadExecutor(1, 300, 20000, new DefaultThreadFactory("AbstractPoolClient-initPool-", true));

    private final AtomicInteger idx = new AtomicInteger();

    protected SharedObjectFactory factory;

    protected ArrayList<Channel> channels;

    protected int connections;

    // Whether the connection pool has been initialized
    protected volatile boolean poolInit;

    public AbstractSharedPoolClient(URL url) {
        super(url);
        connections = url.getIntParameter(URLParamType.minClientConnection.getName(), URLParamType.minClientConnection.getIntValue());
        if (connections <= 0) {
            connections = URLParamType.minClientConnection.getIntValue();
        }
    }

    protected void initPool() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract SharedObjectFactory createChannelFactory();

    protected void initConnections(boolean async) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void createConnections() {
        for (Channel channel : channels) {
            try {
                channel.open();
                // if any channel is successfully created, the ALIVE status will be set
                state = ChannelState.ALIVE;
            } catch (Exception e) {
                LoggerUtil.error("NettyClient init pool create connect Error: url=" + url.getUri(), e);
            }
        }
        poolInit = true;
        if (state == ChannelState.UNINIT) {
            // set state to UNALIVE, so that the heartbeat can be triggered if failed to create connections.
            state = ChannelState.UNALIVE;
        }
    }

    protected Channel getChannel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void closeAllChannels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
