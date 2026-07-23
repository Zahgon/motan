/*
 *
 *   Copyright 2009-2024 Weibo, Inc.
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
package com.weibo.api.motan.runtime.meta;

import com.weibo.api.motan.rpc.*;
import com.weibo.api.motan.runtime.GlobalRuntime;
import java.lang.reflect.Method;

/**
 * server end MetaService implementation.
 *
 * @author zhanglei28
 * @date 2024/3/13.
 */
public class MetaServiceProvider implements Provider<MetaService> {

    // singleton
    private static final MetaServiceProvider instance = new MetaServiceProvider();

    private MetaServiceProvider() {
    }

    public static MetaServiceProvider getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Response call(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void destroy() {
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
    public URL getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<MetaService> getInterface() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Method lookupMethod(String methodName, String methodDesc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MetaService getImpl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
