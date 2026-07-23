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
package com.weibo.api.motan.protocol.support;

import com.weibo.api.motan.common.MotanConstants;
import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.core.extension.Activation;
import com.weibo.api.motan.core.extension.ActivationComparator;
import com.weibo.api.motan.core.extension.ExtensionLoader;
import com.weibo.api.motan.core.extension.SpiMeta;
import com.weibo.api.motan.exception.MotanErrorMsgConstant;
import com.weibo.api.motan.exception.MotanFrameworkException;
import com.weibo.api.motan.filter.Filter;
import com.weibo.api.motan.filter.InitializableFilter;
import com.weibo.api.motan.rpc.*;
import com.weibo.api.motan.runtime.RuntimeInfoKeys;
import com.weibo.api.motan.util.CollectionUtil;
import com.weibo.api.motan.util.LoggerUtil;
import com.weibo.api.motan.util.MotanGlobalConfigUtil;
import com.weibo.api.motan.util.StringTools;
import org.apache.commons.lang3.StringUtils;
import java.lang.reflect.Method;
import java.util.*;
import static com.weibo.api.motan.common.MotanConstants.DISABLE_FILTER_PREFIX;

/**
 * Decorate the protocol, to add more features.
 *
 * @author fishermen
 * @version V1.0 created at: 2013-5-30
 */
public class ProtocolFilterDecorator implements Protocol {

    private Protocol protocol;

    public ProtocolFilterDecorator(Protocol protocol) {
        if (protocol == null) {
            throw new MotanFrameworkException("Protocol is null when construct ProtocolFilterDecorator", MotanErrorMsgConstant.FRAMEWORK_INIT_ERROR);
        }
        this.protocol = protocol;
    }

    @Override
    public <T> Exporter<T> export(Provider<T> provider, URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> Referer<T> refer(Class<T> clz, URL url, URL serviceUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void destroy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> Referer<T> decorateRefererFilter(Referer<T> referer, URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T> Referer<T> decorateWithFilter(Referer<T> referer, URL url) {
        List<Filter> filters = getFilters(url, MotanConstants.NODE_TYPE_REFERER);
        Referer<T> lastRef = referer;
        for (Filter filter : filters) {
            final Filter f = filter;
            if (f instanceof InitializableFilter) {
                ((InitializableFilter) f).init(lastRef);
            }
            final Referer<T> lr = lastRef;
            lastRef = new Referer<T>() {

                @Override
                public Response call(Request request) {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public String desc() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public void destroy() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public Class<T> getInterface() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public URL getUrl() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public void init() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public boolean isAvailable() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public int activeRefererCount() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public URL getServiceUrl() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public Map<String, Object> getRuntimeInfo() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }
            };
        }
        return lastRef;
    }

    private <T> Provider<T> decorateWithFilter(final Provider<T> provider, URL url) {
        List<Filter> filters = getFilters(url, MotanConstants.NODE_TYPE_SERVICE);
        if (filters == null || filters.isEmpty()) {
            return provider;
        }
        Provider<T> lastProvider = provider;
        for (Filter filter : filters) {
            final Filter f = filter;
            if (f instanceof InitializableFilter) {
                ((InitializableFilter) f).init(lastProvider);
            }
            final Provider<T> lp = lastProvider;
            lastProvider = new Provider<T>() {

                @Override
                public Response call(Request request) {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public String desc() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public void destroy() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public Class<T> getInterface() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public Method lookupMethod(String methodName, String methodDesc) {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public URL getUrl() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public void init() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public boolean isAvailable() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public T getImpl() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public Map<String, Object> getRuntimeInfo() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }
            };
        }
        return lastProvider;
    }

    @SuppressWarnings("unchecked")
    private Map<String, Object> addFilterRuntimeInfo(Map<String, Object> baseRuntimeInfo, Filter f) {
        if (baseRuntimeInfo != null) {
            Map<String, Object> filterRuntimeInfos = f.getRuntimeInfo();
            // append filter runtime info to referer/provider runtime info
            if (!CollectionUtil.isEmpty(filterRuntimeInfos)) {
                Object filterInfos = baseRuntimeInfo.get(RuntimeInfoKeys.FILTER_KEY);
                if (!(filterInfos instanceof Map)) {
                    filterInfos = new HashMap<String, Object>();
                    baseRuntimeInfo.put(RuntimeInfoKeys.FILTER_KEY, filterInfos);
                }
                ((Map<String, Object>) filterInfos).put(f.getClass().getSimpleName(), filterRuntimeInfos);
            }
        }
        return baseRuntimeInfo;
    }

    protected List<Filter> getFilters(URL url, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
