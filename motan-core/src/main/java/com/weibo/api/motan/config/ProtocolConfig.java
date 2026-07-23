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
package com.weibo.api.motan.config;

import com.weibo.api.motan.config.annotation.ConfigDesc;
import java.util.Map;

/**
 * protocol
 *
 * @author fishermen
 * @version V1.0 created at: 2013-5-16
 */
public class ProtocolConfig extends AbstractConfig {

    private static final long serialVersionUID = 7605496816982926360L;

    // 服务协议
    private String name;

    // 序列化方式
    private String serialization;

    // 协议编码
    private String codec;

    // IO线程池大小
    private Integer iothreads;

    // 请求超时
    protected Integer requestTimeout;

    // client最小连接数
    protected Integer minClientConnection;

    // client最大连接数
    protected Integer maxClientConnection;

    protected Integer maxConnectionPerGroup;

    // 最小工作pool线程数
    protected Integer minWorkerThread;

    // 最大工作pool线程数
    protected Integer maxWorkerThread;

    // 请求响应包的最大长度限制
    protected Integer maxContentLength;

    // server支持的最大连接数
    protected Integer maxServerConnection;

    // 连接池管理方式，是否lifo
    protected Boolean poolLifo;

    // 是否延迟init
    protected Boolean lazyInit;

    // endpoint factory
    protected String endpointFactory;

    // 采用哪种cluster 的实现
    protected String cluster;

    // loadbalance 方式
    protected String loadbalance;

    // high available strategy
    protected String haStrategy;

    // server worker queue size
    protected Integer workerQueueSize;

    // server accept connections count
    protected Integer acceptConnections;

    // proxy type, like jdk or javassist
    protected String proxy;

    // filter, 多个filter用","分割，blank string 表示采用默认的filter配置
    protected String filter;

    // retry count if call failure
    protected Integer retries;

    // if the request is called async, a taskFuture result will be sent back.
    protected Boolean async;

    // 是否缺省配置
    private Boolean isDefault;

    // 扩展参数
    private Map<String, String> parameters;

    @ConfigDesc(key = "protocol", required = true)
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSerialization() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSerialization(String serialization) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setParameters(Map<String, String> parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getIothreads() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIothreads(Integer iothreads) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCodec() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCodec(String codec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getIsDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIsDefault(Boolean isDefault) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getRequestTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRequestTimeout(Integer requestTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMinClientConnection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMinClientConnection(Integer minClientConnection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMaxClientConnection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxClientConnection(Integer maxClientConnection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMaxConnectionPerGroup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxConnectionPerGroup(Integer maxConnectionPerGroup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMinWorkerThread() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMinWorkerThread(Integer minWorkerThread) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMaxWorkerThread() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxWorkerThread(Integer maxWorkerThread) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMaxContentLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxContentLength(Integer maxContentLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMaxServerConnection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxServerConnection(Integer maxServerConnection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getPoolLifo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPoolLifo(Boolean poolLifo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getLazyInit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLazyInit(Boolean lazyInit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEndpointFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEndpointFactory(String endpointFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCluster() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCluster(String cluster) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLoadbalance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLoadbalance(String loadbalance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getHaStrategy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHaStrategy(String haStrategy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getWorkerQueueSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setWorkerQueueSize(Integer workerQueueSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getAcceptConnections() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAcceptConnections(Integer acceptConnections) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProxy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProxy(String proxy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFilter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFilter(String filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getRetries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRetries(Integer retries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAsync(Boolean async) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefault(boolean isDefault) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean isDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
