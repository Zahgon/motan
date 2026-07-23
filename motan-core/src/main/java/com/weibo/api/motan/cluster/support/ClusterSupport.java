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

import com.weibo.api.motan.closable.ShutDownHook;
import com.weibo.api.motan.cluster.Cluster;
import com.weibo.api.motan.cluster.HaStrategy;
import com.weibo.api.motan.cluster.LoadBalance;
import com.weibo.api.motan.cluster.loadbalance.GroupWeightLoadBalanceWrapper;
import com.weibo.api.motan.common.MotanConstants;
import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.core.extension.ExtensionLoader;
import com.weibo.api.motan.exception.MotanErrorMsgConstant;
import com.weibo.api.motan.exception.MotanFrameworkException;
import com.weibo.api.motan.protocol.support.ProtocolFilterDecorator;
import com.weibo.api.motan.registry.NotifyListener;
import com.weibo.api.motan.registry.Registry;
import com.weibo.api.motan.registry.RegistryFactory;
import com.weibo.api.motan.rpc.Protocol;
import com.weibo.api.motan.rpc.Referer;
import com.weibo.api.motan.rpc.URL;
import com.weibo.api.motan.util.*;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import java.util.*;
import java.util.concurrent.*;

/**
 * Notify cluster the referers have changed.
 *
 * @author fishermen
 * @version V1.0 created at: 2013-5-31
 */
public class ClusterSupport<T> implements NotifyListener, StatisticCallback {

    private static ConcurrentHashMap<String, Protocol> protocols = new ConcurrentHashMap<>();

    private static ScheduledExecutorService executorService = Executors.newScheduledThreadPool(1);

    private static Set<ClusterSupport<?>> refreshSet = new HashSet<>();

    static {
        executorService.scheduleAtFixedRate(() -> {
            for (ClusterSupport<?> clusterSupport : refreshSet) {
                clusterSupport.refreshReferers();
            }
        }, MotanConstants.REFRESH_PERIOD, MotanConstants.REFRESH_PERIOD, TimeUnit.SECONDS);
        ShutDownHook.registerShutdownHook(() -> {
            if (!executorService.isShutdown()) {
                executorService.shutdown();
            }
        });
    }

    private Cluster<T> cluster;

    private List<URL> registryUrls;

    private URL url;

    private Class<T> interfaceClass;

    private Protocol protocol;

    private ConcurrentHashMap<URL, List<Referer<T>>> registryReferers = new ConcurrentHashMap<>();

    private int selectNodeCount;

    private ConcurrentHashMap<URL, Map<String, GroupUrlsSelector>> registryGroupUrlsSelectorMap = new ConcurrentHashMap<>();

    public ClusterSupport(Class<T> interfaceClass, List<URL> registryUrls, URL refUrl) {
        this.registryUrls = registryUrls;
        this.interfaceClass = interfaceClass;
        this.url = refUrl;
        protocol = getDecorateProtocol(url.getProtocol());
        int maxConnectionCount = this.url.getIntParameter(URLParamType.maxConnectionPerGroup.getName(), URLParamType.maxConnectionPerGroup.getIntValue());
        int maxClientConnection = this.url.getIntParameter(URLParamType.maxClientConnection.getName(), URLParamType.maxClientConnection.getIntValue());
        selectNodeCount = (int) Math.ceil(1.0 * maxConnectionCount / maxClientConnection);
    }

    public void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void destroy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Registry getRegistry(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private URL toSubscribeUrl(URL url) {
        URL subUrl = url.createCopy();
        subUrl.addParameter(URLParamType.nodeType.getName(), MotanConstants.NODE_TYPE_SERVICE);
        return subUrl;
    }

    @Override
    public synchronized void notify(URL registryUrl, List<URL> urls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void doRefreshReferersByUrls(URL registryUrl, List<URL> serviceUrls) {
        List<Referer<T>> newReferers = new ArrayList<>();
        for (URL u : serviceUrls) {
            if (!u.canServe(url)) {
                continue;
            }
            Referer<T> referer = getExistingReferer(u, registryReferers.get(registryUrl));
            if (referer == null) {
                // careful u: serverURL, refererURL的配置会被serverURL的配置覆盖
                URL refererURL = u.createCopy();
                mergeClientConfigs(refererURL);
                // notice that:
                // refererURL is client side url with client side group. this group used to count client side metrics.
                // u is the original server url with original server group. this group used to control group traffic by group weight.
                referer = protocol.refer(interfaceClass, refererURL, u);
            }
            if (referer != null) {
                newReferers.add(referer);
            }
        }
        if (CollectionUtil.isEmpty(newReferers)) {
            onRegistryEmpty(registryUrl);
            return;
        }
        // 此处不销毁referers，由cluster进行销毁
        registryReferers.put(registryUrl, newReferers);
        refreshCluster();
    }

    protected List<URL> selectUrls(URL registryUrl, List<URL> urls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<URL> doSelectUrls(URL registryUrl) {
        List<URL> result = new ArrayList<>();
        Map<String, GroupUrlsSelector> selectors = registryGroupUrlsSelectorMap.getOrDefault(registryUrl, Collections.emptyMap());
        for (Map.Entry<String, GroupUrlsSelector> entry : selectors.entrySet()) {
            List<URL> urls = entry.getValue().selectUrls();
            result.addAll(urls);
            LoggerUtil.info("ClusterSupport select group urls: registry={} service={} group={} expectSize={} size={} urls={}", registryUrl.getUri(), url.getIdentity(), entry.getKey(), entry.getValue().getSelectSize(), urls.size(), getIdentities(urls));
        }
        return result;
    }

    protected void refreshReferers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 检查urls中的第一个url是否为权重信息。 如果是权重信息则把权重信息传递给loadbalance，并移除权重url。
     *
     * @param urls
     */
    private void processWeights(List<URL> urls) {
        if (urls != null && !urls.isEmpty()) {
            URL ruleUrl = urls.get(0);
            // 没有权重时需要传递默认值。因为可能是变更时去掉了权重
            String weights = URLParamType.weights.getValue();
            if ("rule".equalsIgnoreCase(ruleUrl.getProtocol())) {
                weights = ruleUrl.getParameter(URLParamType.weights.getName(), URLParamType.weights.getValue());
                urls.remove(0);
            }
            LoggerUtil.info("refresh weight. weight=" + weights);
            this.cluster.getLoadBalance().setWeightString(weights);
        }
    }

    private void onRegistryEmpty(URL excludeRegistryUrl) {
        boolean noMoreOtherRefers = registryReferers.size() == 1 && registryReferers.containsKey(excludeRegistryUrl);
        if (noMoreOtherRefers && !url.getBooleanParameter(URLParamType.clusterEmptyNodeNotify.getName(), false)) {
            LoggerUtil.warn(String.format("Ignore notify for no more referers in this cluster, registry: %s, cluster=%s", excludeRegistryUrl, getUrl()));
        } else {
            registryReferers.remove(excludeRegistryUrl);
            refreshCluster();
        }
    }

    protected Protocol getDecorateProtocol(String protocolName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Referer<T> getExistingReferer(URL url, List<Referer<T>> referers) {
        if (referers == null) {
            return null;
        }
        for (Referer<T> r : referers) {
            if (ObjectUtils.equals(url, r.getServiceUrl()) || ObjectUtils.equals(url, r.getUrl())) {
                return r;
            }
        }
        return null;
    }

    /**
     * refererURL的扩展参数中，除了application、module外，其他参数被client覆盖， 如果client没有则使用referer的参数
     *
     * @param refererURL
     */
    private void mergeClientConfigs(URL refererURL) {
        String application = refererURL.getParameter(URLParamType.application.getName(), URLParamType.application.getValue());
        String module = refererURL.getParameter(URLParamType.module.getName(), URLParamType.module.getValue());
        refererURL.addParameters(this.url.getParameters());
        refererURL.addParameter(URLParamType.application.getName(), application);
        refererURL.addParameter(URLParamType.module.getName(), module);
    }

    private void refreshCluster() {
        List<Referer<T>> referers = new ArrayList<>();
        for (List<Referer<T>> refs : registryReferers.values()) {
            referers.addAll(refs);
        }
        cluster.onRefresh(referers);
    }

    public Cluster<T> getCluster() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public URL getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getIdentities(List<URL> urls) {
        if (urls == null || urls.isEmpty()) {
            return "[]";
        }
        StringBuilder builder = new StringBuilder();
        builder.append("[");
        for (URL u : urls) {
            builder.append(u.getIdentity()).append(",");
        }
        builder.setLength(builder.length() - 1);
        builder.append("]");
        return builder.toString();
    }

    @SuppressWarnings("unchecked")
    private void prepareCluster() {
        String clusterName = url.getParameter(URLParamType.cluster.getName(), URLParamType.cluster.getValue());
        String loadbalanceName = url.getParameter(URLParamType.loadbalance.getName(), URLParamType.loadbalance.getValue());
        String haStrategyName = url.getParameter(URLParamType.haStrategy.getName(), URLParamType.haStrategy.getValue());
        cluster = ExtensionLoader.getExtensionLoader(Cluster.class).getExtension(clusterName);
        // just check if load balance spi exists as early as possible.
        LoadBalance<T> loadBalance = ExtensionLoader.getExtensionLoader(LoadBalance.class).getExtension(loadbalanceName);
        HaStrategy<T> ha = ExtensionLoader.getExtensionLoader(HaStrategy.class).getExtension(haStrategyName);
        ha.setUrl(url);
        // Use GroupWeightLoadBalance uniformly to add group weight capabilities to specific LB
        GroupWeightLoadBalanceWrapper<T> groupWeightLoadBalance = new GroupWeightLoadBalanceWrapper<T>(loadbalanceName);
        groupWeightLoadBalance.init(url);
        cluster.setLoadBalance(groupWeightLoadBalance);
        cluster.setHaStrategy(ha);
        cluster.setUrl(url);
    }

    @Override
    public String statisticCallback() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private class GroupUrlsSelector {

        private List<URL> baseUrls;

        private int selectSize;

        GroupUrlsSelector() {
            baseUrls = new ArrayList<>();
            selectSize = selectNodeCount;
        }

        void updateBaseUrls(List<URL> newBaseUrls) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        List<URL> selectUrls() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        int getSelectSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void setSelectSize(int selectSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        int getBaseUrlsSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
