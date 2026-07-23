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

import com.weibo.api.motan.exception.MotanErrorMsgConstant;
import com.weibo.api.motan.exception.MotanFrameworkException;
import com.weibo.api.motan.exception.MotanServiceException;
import com.weibo.api.motan.rpc.URL;
import com.weibo.api.motan.util.NetUtils;
import com.weibo.api.motan.util.ReflectUtil;
import org.apache.commons.lang3.StringUtils;
import java.util.*;

/**
 * <pre>
 * Interface config，
 *
 * 配置约定
 * 	  1 service 和 referer 端相同的参数的含义一定相同；
 *    2 service端参数的覆盖策略：protocol--basicConfig--service，前面的配置会被后面的config参数覆盖；
 *    3 registry 参数不进入service、referer端的参数列表；
 *    4 referer端从注册中心拿到参数后，先用referer端的参数覆盖，然后再使用该service
 * </pre>
 *
 * @author fishermen
 * @version V1.0 created at: 2013-5-27
 */
public class AbstractInterfaceConfig extends AbstractConfig {

    private static final long serialVersionUID = 4776516803466933310L;

    // 暴露、使用的协议，暴露可以使用多种协议，但client只能用一种协议进行访问，原因是便于client的管理
    protected List<ProtocolConfig> protocols;

    // 注册中心的配置列表
    protected List<RegistryConfig> registries;

    // 解析后的所有注册中心url
    protected List<URL> registryUrls = new ArrayList<>();

    // 扩展配置点
    protected ExtConfig extConfig;

    // 应用名称
    protected String application;

    // 模块名称
    protected String module;

    // 分组
    protected String group;

    // 服务版本
    protected String version;

    // 代理类型
    protected String proxy;

    // 过滤器
    protected String filter;

    // 最大并发调用
    protected Integer actives;

    // 是否异步
    protected Boolean async;

    // 服务接口的失败mock实现类名
    protected String mock;

    // 是否共享 channel
    protected Boolean shareChannel;

    // if throw exception when call failure，the default value is ture
    protected Boolean throwException;

    // 请求超时时间
    protected Integer requestTimeout;

    // 是否注册
    protected Boolean register;

    // 是否记录访问日志，true记录，false不记录
    protected String accessLog;

    // 是否进行check，如果为true，则在监测失败后抛异常
    protected String check;

    // 重试次数
    protected Integer retries;

    // 是否开启gzip压缩
    protected Boolean usegz;

    // 进行gzip压缩的最小阈值，usegz开启，且大于此值时才进行gzip压缩。单位Byte
    protected Integer mingzSize;

    protected String codec;

    protected String localServiceAddress;

    protected Integer backupRequestDelayTime;

    protected String backupRequestDelayRatio;

    protected String backupRequestSwitcherName;

    protected String backupRequestMaxRetryRatio;

    // 是否需要传输rpc server 端业务异常栈。默认true
    protected Boolean transExceptionStack;

    protected Integer slowThreshold;

    protected String mixGroups;

    protected Boolean asyncInitConnection;

    protected Integer fusingThreshold;

    protected Integer connectTimeout;

    // the group name of the sandbox
    protected String sandboxGroups;

    // the group name of the backup
    protected String backupGroups;

    // the group name of the grey
    protected String greyGroups;

    public String getGreyGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGreyGroups(String greyGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSandboxGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSandboxGroups(String sandboxGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBackupGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBackupGroups(String backupGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getRetries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRetries(Integer retries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersion(String version) {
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

    public String getApplication() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setApplication(String application) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getModule() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setModule(String module) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getGroup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGroup(String group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAccessLog() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAccessLog(String accessLog) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<RegistryConfig> getRegistries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRegistries(List<RegistryConfig> registries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExtConfig getExtConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExtConfig(ExtConfig extConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRegistry(RegistryConfig registry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getActives() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setActives(Integer actives) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAsync(Boolean async) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMock(String mock) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCheck() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Deprecated
    public void setCheck(Boolean check) {
        this.check = String.valueOf(check);
    }

    public void setCheck(String check) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getShareChannel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setShareChannel(Boolean shareChannel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ProtocolConfig> getProtocols() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProtocols(List<ProtocolConfig> protocols) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProtocol(ProtocolConfig protocol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getThrowException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setThrowException(Boolean throwException) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getRequestTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRequestTimeout(Integer requestTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasProtocol() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getRegister() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRegister(Boolean register) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLocalServiceAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLocalServiceAddress(String localServiceAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getUsegz() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUsegz(Boolean usegz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMingzSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMingzSize(Integer mingzSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCodec() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCodec(String codec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getBackupRequestDelayTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBackupRequestDelayTime(Integer backupRequestDelayTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBackupRequestDelayRatio() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBackupRequestDelayRatio(String backupRequestDelayRatio) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBackupRequestSwitcherName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBackupRequestSwitcherName(String backupRequestSwitcherName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBackupRequestMaxRetryRatio() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBackupRequestMaxRetryRatio(String backupRequestMaxRetryRatio) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getTransExceptionStack() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTransExceptionStack(Boolean transExceptionStack) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMixGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMixGroups(String mixGroups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRegistryUrls(List<URL> registryUrls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getAsyncInitConnection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAsyncInitConnection(Boolean asyncInitConnection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getFusingThreshold() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFusingThreshold(Integer fusingThreshold) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getConnectTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConnectTimeout(Integer connectTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // 解析注册中心URL
    protected void loadRegistryUrls() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void checkInterfaceAndMethods(Class<?> interfaceClass, List<MethodConfig> methods) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getLocalHostAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getSlowThreshold() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSlowThreshold(int slowThreshold) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<URL> getRegistryUrls() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
