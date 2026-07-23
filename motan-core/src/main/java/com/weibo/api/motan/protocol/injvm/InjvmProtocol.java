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
package com.weibo.api.motan.protocol.injvm;

import com.weibo.api.motan.core.extension.SpiMeta;
import com.weibo.api.motan.exception.MotanErrorMsgConstant;
import com.weibo.api.motan.exception.MotanServiceException;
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
 * JVM 节点内部的调用
 *
 * <pre>
 * 		1) provider 和 referer 相对应
 * 		2) provider 需要在被consumer refer 之前需要 export
 * </pre>
 *
 * @author maijunsheng
 */
@SpiMeta(name = "injvm")
public class InjvmProtocol extends AbstractProtocol {

    @Override
    protected <T> Exporter<T> createExporter(Provider<T> provider, URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected <T> Referer<T> createReferer(Class<T> clz, URL url, URL serviceUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * injvm provider
     *
     * @author maijunsheng
     *
     * @param <T>
     */
    class InJvmExporter<T> extends AbstractExporter<T> {

        public InJvmExporter(Provider<T> provider, URL url) {
            super(provider, url);
        }

        @SuppressWarnings("unchecked")
        @Override
        public void unexport() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected boolean doInit() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void destroy() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * injvm consumer
     *
     * @author maijunsheng
     *
     * @param <T>
     */
    class InjvmReferer<T> extends AbstractReferer<T> {

        private Exporter<T> exporter;

        public InjvmReferer(Class<T> clz, URL url, URL serviceUrl) {
            super(clz, url, serviceUrl);
        }

        @Override
        protected Response doCall(Request request) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        @Override
        protected boolean doInit() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void destroy() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
