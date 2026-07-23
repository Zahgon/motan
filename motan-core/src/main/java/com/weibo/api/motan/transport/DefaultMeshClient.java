/*
 *
 *   Copyright 2009-2023 Weibo, Inc.
 *
 *     Licensed under the Apache License, Version 2.0 (the "License");
 *     you may not use this file except in compliance with the License.
 *     You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 *     Unless required by applicable law or agreed to in writing, software
 *     distributed under the License is distributed on an "AS IS" BASIS,
 *     WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *     See the License for the specific language governing permissions and
 *     limitations under the License.
 *
 */
package com.weibo.api.motan.transport;

import com.weibo.api.motan.common.MotanConstants;
import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.exception.MotanFrameworkException;
import com.weibo.api.motan.exception.MotanServiceException;
import com.weibo.api.motan.protocol.rpc.DefaultRpcReferer;
import com.weibo.api.motan.protocol.support.ProtocolFilterDecorator;
import com.weibo.api.motan.protocol.v2motan.MotanV2Protocol;
import com.weibo.api.motan.rpc.*;
import com.weibo.api.motan.runtime.RuntimeInfoKeys;
import com.weibo.api.motan.serialize.DeserializableObject;
import com.weibo.api.motan.util.LoggerUtil;
import com.weibo.api.motan.util.MotanFrameworkUtil;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * @author zhanglei28
 * @date 2022/12/27.
 */
public class DefaultMeshClient implements MeshClient {

    // package-private for test
    static final DefaultMeshClient DEFAULT_MESH_CLIENT;

    Referer<MeshClient> innerReferer;

    private URL meshUrl;

    static {
        URL defaultUrl = new URL(MotanConstants.PROTOCOL_MOTAN2, MotanConstants.MESH_DEFAULT_HOST, MotanConstants.MESH_DEFAULT_PORT, MeshClient.class.getName(), getDefaultParams());
        // only create instance, should be initialized before using
        DEFAULT_MESH_CLIENT = new DefaultMeshClient(defaultUrl);
    }

    // global default client
    public static DefaultMeshClient getDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, String> getDefaultParams() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // build without initializing
    public DefaultMeshClient(URL url) {
        this.meshUrl = url;
    }

    @Override
    public Class getInterface() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Response call(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> T call(Request request, Class<T> returnType) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResponseFuture asyncCall(Request request, Class<?> returnType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAvailable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String desc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void destroy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public URL getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class InnerMeshReferer<MeshClient> extends DefaultRpcReferer<MeshClient> {

        public InnerMeshReferer(Class<MeshClient> clz, URL url) {
            super(clz, url, url);
        }

        @Override
        public Response call(Request request) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Response doCall(Request request) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Override
    public Map<String, Object> getRuntimeInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
