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
package com.weibo.api.motan.registry.support;

import com.weibo.api.motan.common.MotanConstants;
import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.registry.NotifyListener;
import com.weibo.api.motan.registry.Registry;
import com.weibo.api.motan.rpc.URL;
import com.weibo.api.motan.runtime.RuntimeInfoKeys;
import com.weibo.api.motan.util.ConcurrentHashSet;
import com.weibo.api.motan.util.LoggerUtil;
import com.weibo.api.motan.util.MotanSwitcherUtil;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * <pre>
 * Abstract registry。
 *
 * 对进出的url都进行createCopy保护，避免registry中的对象被修改，避免潜在的并发问题。
 *
 * </pre>
 *
 * @author fishermen
 * @version V1.0 created at: 2013-5-28
 */
public abstract class AbstractRegistry implements Registry {

    private ConcurrentHashMap<URL, Map<String, List<URL>>> subscribedCategoryResponses = new ConcurrentHashMap<>();

    private URL registryUrl;

    private Set<URL> registeredServiceUrls = new ConcurrentHashSet<>();

    protected String registryClassName = this.getClass().getSimpleName();

    public AbstractRegistry(URL url) {
        this.registryUrl = url.createCopy();
        // register a heartbeat switcher to perceive service state change and change available state
        MotanSwitcherUtil.initSwitcher(MotanConstants.REGISTRY_HEARTBEAT_SWITCHER, false);
        MotanSwitcherUtil.registerSwitcherListener(MotanConstants.REGISTRY_HEARTBEAT_SWITCHER, (key, value) -> {
            if (key != null && value != null) {
                if (value) {
                    available(null);
                } else {
                    unavailable(null);
                }
            }
        });
    }

    @Override
    public void register(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void unregister(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void subscribe(URL url, NotifyListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void unsubscribe(URL url, NotifyListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<URL> discover(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public URL getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Collection<URL> getRegisteredServiceUrls() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void available(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void unavailable(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<URL> getCachedUrls(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void notify(URL refUrl, NotifyListener listener, List<URL> urls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 移除不必提交到注册中心的参数。这些参数不需要被client端感知。
     *
     * @param url url
     */
    private URL removeUnnecessaryParams(URL url) {
        // codec参数不能提交到注册中心，如果client端没有对应的codec会导致client端不能正常请求。
        url.getParameters().remove(URLParamType.codec.getName());
        return url;
    }

    protected abstract void doRegister(URL url);

    protected abstract void doUnregister(URL url);

    protected abstract void doSubscribe(URL url, NotifyListener listener);

    protected abstract void doUnsubscribe(URL url, NotifyListener listener);

    protected abstract List<URL> doDiscover(URL url);

    protected abstract void doAvailable(URL url);

    protected abstract void doUnavailable(URL url);

    @Override
    public Map<String, Object> getRuntimeInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
