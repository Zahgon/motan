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
package com.weibo.api.motan.rpc;

import com.weibo.api.motan.exception.MotanFrameworkException;
import com.weibo.api.motan.runtime.RuntimeInfoKeys;
import com.weibo.api.motan.util.MotanFrameworkUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * abstract referer
 *
 * @param <T>
 * @author maijunsheng
 */
public abstract class AbstractReferer<T> extends AbstractNode implements Referer<T> {

    protected Class<T> clz;

    protected AtomicInteger activeRefererCount = new AtomicInteger(0);

    protected URL serviceUrl;

    public AbstractReferer(Class<T> clz, URL url) {
        super(url);
        this.clz = clz;
        this.serviceUrl = url;
    }

    /**
     * @param clz        the interface class of the service
     * @param url        the URL after merging the client-side configuration
     * @param serviceUrl the original server side URL
     */
    public AbstractReferer(Class<T> clz, URL url, URL serviceUrl) {
        super(url);
        this.clz = clz;
        this.serviceUrl = serviceUrl;
    }

    @Override
    public Class<T> getInterface() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Response call(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int activeRefererCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void incrActiveCount(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void decrActiveCount(Request request, Response response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract Response doCall(Request request);

    @Override
    public String desc() {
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
}
