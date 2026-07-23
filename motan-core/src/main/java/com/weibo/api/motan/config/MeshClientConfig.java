/*
 *
 *   Copyright 2009-2023 Weibo, Inc.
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
package com.weibo.api.motan.config;

import com.weibo.api.motan.common.MotanConstants;
import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.rpc.URL;
import com.weibo.api.motan.runtime.GlobalRuntime;
import com.weibo.api.motan.transport.DefaultMeshClient;
import com.weibo.api.motan.transport.MeshClient;
import com.weibo.api.motan.util.LoggerUtil;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * @author zhanglei28
 * @date 2022/12/23.
 */
public class MeshClientConfig extends AbstractConfig {

    // ---------- configuration items ------------
    // mesh proxy port
    protected Integer port;

    // mesh management port
    protected Integer mport;

    // mesh host ip
    protected String host;

    // default application for all services
    protected String application;

    protected Integer minClientConnection;

    protected Integer maxClientConnection;

    protected String serialization;

    protected Integer connectTimeout;

    protected Integer requestTimeout;

    // the maximum length limit of the request or response packet
    protected Integer maxContentLength;

    // the filters decorated on the mesh client
    protected String filter;

    protected String accessLog;

    // min gzip size
    protected Integer mingzSize;

    // specify the endpoint used, such as using unix socket
    protected String endpointFactory;

    // specify motan protocol codec (such as 'motan' using the motan1 protocol)
    protected String codec;

    protected String check;

    protected Boolean asyncInitConnection;

    protected Integer fusingThreshold;

    // ---------- internal variable ------------
    protected MeshClient meshClient;

    protected URL url;

    protected AtomicBoolean initialized = new AtomicBoolean(false);

    public MeshClient getMeshClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected synchronized void initMeshClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected synchronized void destroy() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void buildMeshClientUrl() {
        Map<String, String> params = DefaultMeshClient.getDefaultParams();
        appendConfigParams(params);
        url = new URL(params.get(URLParamType.protocol.getName()), host == null ? MotanConstants.MESH_DEFAULT_HOST : host, port == null ? MotanConstants.MESH_DEFAULT_PORT : port, MeshClient.class.getName(), params);
    }

    public Integer getPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPort(Integer port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMport() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMport(Integer mport) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getHost() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHost(String host) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getApplication() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setApplication(String application) {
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

    public String getSerialization() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSerialization(String serialization) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getConnectTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConnectTimeout(Integer connectTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getRequestTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRequestTimeout(Integer requestTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMaxContentLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxContentLength(Integer maxContentLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFilter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFilter(String filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAccessLog() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAccessLog(String accessLog) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMingzSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMingzSize(Integer mingzSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEndpointFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEndpointFactory(String endpointFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCodec() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCodec(String codec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCheck() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCheck(String check) {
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
}
