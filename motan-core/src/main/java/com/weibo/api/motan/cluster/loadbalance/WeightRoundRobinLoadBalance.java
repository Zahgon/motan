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
package com.weibo.api.motan.cluster.loadbalance;

import com.weibo.api.motan.core.extension.SpiMeta;
import com.weibo.api.motan.rpc.Referer;
import com.weibo.api.motan.rpc.Request;
import com.weibo.api.motan.rpc.URL;
import com.weibo.api.motan.util.CollectionUtil;
import com.weibo.api.motan.util.LoggerUtil;
import com.weibo.api.motan.util.MathUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Adaptive Weighted Round Robin Load Balancing
 * Use simple RoundRobin Load Balancing when all nodes have the same weight;
 * WeightRing Load Balancing are used when size of nodes is small and the sum of weights is small.
 * Otherwise, use SlidingWindowWeightedRoundRobin Load Balancing which is improved from Nginx SWRR.
 *
 * @author zhanglei28
 * @date 2024/3/19.
 */
@SpiMeta(name = "wrr")
public class WeightRoundRobinLoadBalance<T> extends AbstractWeightedLoadBalance<T> {

    volatile Selector<T> selector;

    @Override
    public boolean canSelectMulti() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Referer<T> doSelect(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    synchronized void notifyWeightChange() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getUrlLogInfo() {
        URL url = clusterUrl;
        if (url == null && !CollectionUtil.isEmpty(weightedRefererHolders)) {
            url = weightedRefererHolders.get(0).referer.getUrl();
        }
        return url == null ? "" : url.toSimpleString();
    }

    static class RoundRobinSelector<T> implements Selector<T> {

        private volatile List<WeightedRefererHolder<T>> holders;

        private final AtomicInteger idx = new AtomicInteger(0);

        public RoundRobinSelector(List<WeightedRefererHolder<T>> holders) {
            this.holders = holders;
        }

        @Override
        public Referer<T> select(Request request) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void refresh(List<WeightedRefererHolder<T>> holders) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class WeightedRingSelector<T> implements Selector<T> {

        static final int MAX_REFERER_SIZE = 256;

        // The maximum space occupied by the weight ring。 default is 5KB
        static final int MAX_TOTAL_WEIGHT = 256 * 20;

        private final List<WeightedRefererHolder<T>> holders;

        private final AtomicInteger ringIndex = new AtomicInteger(0);

        private final int[] weights;

        private final byte[] weightRing;

        public WeightedRingSelector(List<WeightedRefererHolder<T>> holders, int totalWeight, int[] weights) {
            this.holders = holders;
            this.weightRing = new byte[totalWeight];
            this.weights = weights;
            initWeightRing();
        }

        private void initWeightRing() {
            int ringIndex = 0;
            for (int i = 0; i < weights.length; i++) {
                for (int j = 0; j < weights[i]; j++) {
                    weightRing[ringIndex++] = (byte) i;
                }
            }
            if (ringIndex != weightRing.length) {
                // should not happen. just log it.
                LoggerUtil.error("WeightedRingSelector initWeightRing with wrong totalWeight. expect:" + weightRing.length + ", actual:" + ringIndex);
            }
            CollectionUtil.shuffleByteArray(weightRing);
        }

        public Referer<T> select(Request request) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private int getHolderIndex(int ringIndex) {
            int holderIndex = weightRing[ringIndex % weightRing.length];
            if (holderIndex < 0) {
                // The java byte range is -128~127
                holderIndex += 256;
            }
            return holderIndex;
        }
    }

    /**
     * SlidingWindowWeightedRoundRobinSelector
     */
    static class SlidingWindowWeightedRoundRobinSelector<T> implements Selector<T> {

        static final int DEFAULT_WINDOW_SIZE = 50;

        private final AtomicInteger index = new AtomicInteger(0);

        private int windowSize;

        private final List<SelectorItem<T>> items;

        public SlidingWindowWeightedRoundRobinSelector(List<WeightedRefererHolder<T>> weightedRefererHolders, int[] weights) {
            items = new ArrayList<>(weightedRefererHolders.size());
            init(weightedRefererHolders, weights);
        }

        private void init(List<WeightedRefererHolder<T>> weightedRefererHolders, int[] weights) {
            windowSize = weights.length;
            if (windowSize > DEFAULT_WINDOW_SIZE) {
                // The sliding window size needs to be calculated only when the number of referers is greater than DEFAULT_WINDOW_SIZE
                windowSize = DEFAULT_WINDOW_SIZE;
                // The window size cannot be divided by the number of referers, which ensures that the starting position
                // of the window will gradually change during sliding
                while (weights.length % windowSize == 0) {
                    windowSize--;
                }
            }
            for (int i = 0; i < weights.length; i++) {
                items.add(new SelectorItem<>(weightedRefererHolders.get(i).referer, weights[i]));
            }
        }

        public Referer<T> select(Request request) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class SelectorItem<T> {

        final Referer<T> referer;

        // referer weight
        int weight;

        // current weight
        AtomicInteger currentWeight = new AtomicInteger(0);

        public SelectorItem(Referer<T> referer, int weight) {
            this.referer = referer;
            this.weight = weight;
        }
    }
}
