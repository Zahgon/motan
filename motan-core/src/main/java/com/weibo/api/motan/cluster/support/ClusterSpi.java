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
package com.weibo.api.motan.cluster.support;

import com.weibo.api.motan.cluster.Cluster;
import com.weibo.api.motan.cluster.HaStrategy;
import com.weibo.api.motan.cluster.LoadBalance;
import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.core.extension.SpiMeta;
import com.weibo.api.motan.exception.MotanAbstractException;
import com.weibo.api.motan.exception.MotanErrorMsgConstant;
import com.weibo.api.motan.exception.MotanServiceException;
import com.weibo.api.motan.rpc.*;
import com.weibo.api.motan.runtime.RuntimeInfoKeys;
import com.weibo.api.motan.util.CollectionUtil;
import com.weibo.api.motan.util.ExceptionUtil;
import com.weibo.api.motan.util.MotanFrameworkUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Cluster spi.
 *
 * @author fishermen
 * @version V1.0 created at: 2013-5-21
 */
@SpiMeta(name = "default")
public class ClusterSpi<T> implements Cluster<T> {

    private HaStrategy<T> haStrategy;

    private LoadBalance<T> loadBalance;

    private List<Referer<T>> referers;

    private AtomicBoolean available = new AtomicBoolean(false);

    private URL url;

    @Override
    public void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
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
    public String desc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void destroy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public URL getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setUrl(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAvailable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void onRefresh(List<Referer<T>> referers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAvailable(boolean available) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HaStrategy<T> getHaStrategy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setHaStrategy(HaStrategy<T> haStrategy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LoadBalance<T> getLoadBalance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLoadBalance(LoadBalance<T> loadBalance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Referer<T>> getReferers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Response callFalse(Request request, Exception cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Object> getRuntimeInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Map<String, Object> removeCommonInfos(Referer<?> referer, String... keys) {
        Map<String, Object> refererInfos = referer.getRuntimeInfo();
        if (!CollectionUtil.isEmpty(refererInfos)) {
            for (String key : keys) {
                refererInfos.remove(key);
            }
        }
        return refererInfos;
    }

    private void addCommonInfos(Referer<?> referer, Map<String, Object> infos, String... keys) {
        Map<String, Object> refererInfos = referer.getRuntimeInfo();
        if (!CollectionUtil.isEmpty(refererInfos)) {
            for (String key : keys) {
                if (refererInfos.get(key) != null) {
                    infos.put(key, refererInfos.get(key));
                }
            }
        }
    }
}
