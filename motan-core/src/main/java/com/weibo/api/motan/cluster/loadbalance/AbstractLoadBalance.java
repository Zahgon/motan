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
package com.weibo.api.motan.cluster.loadbalance;

import com.weibo.api.motan.cluster.LoadBalance;
import com.weibo.api.motan.exception.MotanServiceException;
import com.weibo.api.motan.rpc.Referer;
import com.weibo.api.motan.rpc.Request;
import com.weibo.api.motan.rpc.URL;
import com.weibo.api.motan.util.CollectionUtil;
import com.weibo.api.motan.util.LoggerUtil;
import com.weibo.api.motan.util.MotanFrameworkUtil;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * loadbalance
 *
 * @author fishermen
 * @version V1.0 created at: 2013-5-22
 */
public abstract class AbstractLoadBalance<T> implements LoadBalance<T> {

    public static final int MAX_REFERER_COUNT = 10;

    protected URL clusterUrl;

    private List<Referer<T>> referers;

    @Override
    public void init(URL clusterUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onRefresh(List<Referer<T>> referers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void onRefresh(List<Referer<T>> referers, boolean shuffle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Referer<T> select(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void selectToHolder(Request request, List<Referer<T>> refersHolder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<Referer<T>> getReferers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Referer<T> selectFromRandomStart(List<Referer<T>> referers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addToSelectHolderFromStart(List<Referer<T>> referers, List<Referer<T>> refersHolder, int start) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addToSelectHolderFromStart(List<Referer<T>> referers, List<Referer<T>> refersHolder, int start, Referer<T> exclude) {
        int size = referers.size();
        if (size == 0) {
            return;
        }
        int maxSize = MAX_REFERER_COUNT;
        if (exclude != null) {
            maxSize--;
        }
        for (int i = 0, count = 0; i < size && count < maxSize; i++) {
            Referer<T> referer = referers.get((i + start) % size);
            if (referer.isAvailable() && referer != exclude) {
                refersHolder.add(referer);
                count++;
            }
        }
    }

    @Override
    public void setWeightString(String weightString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract Referer<T> doSelect(Request request);

    protected void doSelectToHolder(Request request, List<Referer<T>> refersHolder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
