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

import com.weibo.api.motan.rpc.URL;
import com.weibo.api.motan.util.LoggerUtil;
import org.apache.commons.pool.BasePoolableObjectFactory;

/**
 * @author maijunsheng
 * @version 创建时间：2013-5-31
 */
public class NettyChannelFactory extends BasePoolableObjectFactory {

    private String factoryName;

    private NettyClient nettyClient;

    public NettyChannelFactory(NettyClient nettyClient) {
        super();
        this.nettyClient = nettyClient;
        this.factoryName = "NettyChannelFactory_" + nettyClient.getUrl().getHost() + "_" + nettyClient.getUrl().getPort();
    }

    public String getFactoryName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object makeObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void destroyObject(final Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean validateObject(final Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void activateObject(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
