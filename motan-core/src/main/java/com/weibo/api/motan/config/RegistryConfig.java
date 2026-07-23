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

import com.weibo.api.motan.common.MotanConstants;
import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.config.annotation.ConfigDesc;
import com.weibo.api.motan.registry.RegistryService;
import com.weibo.api.motan.rpc.URL;
import com.weibo.api.motan.util.LoggerUtil;
import com.weibo.api.motan.util.NetUtils;
import com.weibo.api.motan.util.UrlUtils;
import org.apache.commons.lang3.StringUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * registry config
 *
 * @author fishermen
 * @version V1.0 created at: 2013-5-27
 */
public class RegistryConfig extends AbstractConfig {

    private static final long serialVersionUID = 3236055928361714933L;

    // 注册配置名称
    private String name;

    // 注册协议
    private String regProtocol;

    // 注册中心地址，支持多个ip+port，格式：ip1:port1,ip2:port2,ip3，如果没有port，则使用默认的port
    private String address;

    // 注册中心缺省端口
    private Integer port;

    // 注册中心请求超时时间(毫秒)
    private Integer requestTimeout;

    // 注册中心连接超时时间(毫秒)
    private Integer connectTimeout;

    // 注册中心会话超时时间(毫秒)
    private Integer registrySessionTimeout;

    // 失败后重试的时间间隔
    private Integer registryRetryPeriod;

    // 启动时检查注册中心是否存在
    private String check;

    // 在该注册中心上服务是否暴露
    private Boolean register;

    // 在该注册中心上服务是否引用
    private Boolean subscribe;

    private Boolean isDefault;

    // vintage的配置移除策略，@see #RegistryConfig#Excise
    private String excise;

    // 被代理的registry。
    private RegistryConfig proxyRegistry;

    // 在mesh中要使用的registry。用来和mesh 配置中的registry进行关联
    private String meshRegistryName;

    //是否支持动态注册、订阅能力。例如通过mesh代理的注册中心，是否支持动态注册、订阅服务。
    private Boolean dynamic;

    @ConfigDesc(key = "protocol")
    public String getRegProtocol() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRegProtocol(String regProtocol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAddress(String address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPort(Integer port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCheck() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCheck(String check) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Deprecated
    public void setCheck(Boolean check) {
        this.check = String.valueOf(check);
    }

    public Boolean getRegister() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRegister(Boolean register) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getSubscribe() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSubscribe(Boolean subscribe) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getRequestTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRequestTimeout(Integer requestTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getRegistrySessionTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRegistrySessionTimeout(Integer registrySessionTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getRegistryRetryPeriod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRegistryRetryPeriod(Integer registryRetryPeriod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExcise() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExcise(String excise) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefault(boolean isDefault) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean isDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getConnectTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConnectTimeout(Integer connectTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RegistryConfig getProxyRegistry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProxyRegistry(RegistryConfig proxyRegistry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMeshRegistryName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMeshRegistryName(String meshRegistryName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getDynamic() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDynamic(Boolean dynamic) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <pre>
     * vintage 的 excise 方式，static、dynamic、ratio；
     * static表示使用静态列表，不剔除unreachable的node；dynamic完全剔除；ratio按比例提出。
     * 配置方式，ratio直接使用数字，其他使用数字0-100.
     * </pre>
     *
     * @author fishermen
     */
    public enum Excise {

        excise_static("static"), excise_dynamic("dynamic"), excise_ratio("ratio");

        private String name;

        Excise(String n) {
            this.name = n;
        }

        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public List<URL> toURLs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getAddressParams() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
