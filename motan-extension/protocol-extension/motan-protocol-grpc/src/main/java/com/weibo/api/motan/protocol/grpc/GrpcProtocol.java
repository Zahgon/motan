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
package com.weibo.api.motan.protocol.grpc;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import com.weibo.api.motan.common.MotanConstants;
import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.core.DefaultThreadFactory;
import com.weibo.api.motan.core.StandardThreadExecutor;
import com.weibo.api.motan.core.extension.SpiMeta;
import com.weibo.api.motan.protocol.AbstractProtocol;
import com.weibo.api.motan.rpc.AbstractExporter;
import com.weibo.api.motan.rpc.AbstractReferer;
import com.weibo.api.motan.rpc.Exporter;
import com.weibo.api.motan.rpc.Provider;
import com.weibo.api.motan.rpc.Referer;
import com.weibo.api.motan.rpc.Request;
import com.weibo.api.motan.rpc.Response;
import com.weibo.api.motan.rpc.URL;
import com.weibo.api.motan.util.LoggerUtil;
import com.weibo.api.motan.util.MotanFrameworkUtil;

/**
 * @Description GrpcProtocol
 * @author zhanglei
 * @date Oct 13, 2016
 */
@SpiMeta(name = "grpc")
public class GrpcProtocol extends AbstractProtocol {

    protected ConcurrentHashMap<String, GrpcServer> serverMap = new ConcurrentHashMap<String, GrpcServer>();

    @Override
    protected <T> Exporter<T> createExporter(Provider<T> provider, URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected <T> Referer<T> createReferer(Class<T> clz, URL url, URL serviceUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    class GrpcExporter<T> extends AbstractExporter<T> {

        private GrpcServer server;

        public GrpcExporter(Provider<T> provider, URL url, GrpcServer server) {
            super(provider, url);
            this.server = server;
        }

        @SuppressWarnings("unchecked")
        @Override
        public void unexport() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void destroy() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected boolean doInit() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    class GrpcReferer<T> extends AbstractReferer<T> {

        private GrpcClient client;

        public GrpcReferer(Class<T> clz, URL url, URL serviceUrl) {
            super(clz, url, serviceUrl);
            client = new GrpcClient(url, clz);
        }

        @Override
        public void destroy() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Response doCall(Request request) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected boolean doInit() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
