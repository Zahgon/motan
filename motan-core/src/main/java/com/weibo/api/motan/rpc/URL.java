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

import com.weibo.api.motan.common.MotanConstants;
import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.exception.MotanServiceException;
import com.weibo.api.motan.util.MotanFrameworkUtil;
import com.weibo.api.motan.util.StringTools;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * <pre>
 * Desc a referer or a service.
 * 所有获取URL的parameter时（即带参数的getXXX方法），都必须返回对象,避免不经意的修改引发错误，因为
 * 有些地方需要根据是否含这个参数来进行操作。
 *
 * 对于getXXX，当不带defaultValue时，如果不存在就返回null
 * </pre>
 *
 * @author fishermen
 * @version V1.0 created at: 2013-5-16
 */
public class URL {

    private String protocol;

    private String host;

    private int port;

    // interfaceName
    private String path;

    private Map<String, String> parameters;

    private volatile transient Map<String, Number> numbers;

    public URL(String protocol, String host, int port, String path) {
        this(protocol, host, port, path, new HashMap<>());
    }

    public URL(String protocol, String host, int port, String path, Map<String, String> parameters) {
        this.protocol = protocol;
        this.host = host;
        this.port = port;
        this.path = removeAsyncPath(path);
        if (parameters == null) {
            parameters = new HashMap<>();
        }
        this.parameters = parameters;
    }

    public static URL valueOf(String url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String buildHostPortStr(String host, int defaultPort) {
        if (defaultPort <= 0) {
            return host;
        }
        int idx = host.indexOf(":");
        if (idx < 0) {
            return host + ":" + defaultPort;
        }
        int port = Integer.parseInt(host.substring(idx + 1));
        if (port <= 0) {
            return host.substring(0, idx + 1) + defaultPort;
        }
        return host;
    }

    public URL createCopy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProtocol() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProtocol(String protocol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getHost() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHost(String host) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPort(int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPath(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getGroup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getApplication() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getModule() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getParameter(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getParameter(String name, String defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMethodParameter(String methodName, String paramDesc, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMethodParameter(String methodName, String paramDesc, String name, String defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addParameter(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeParameter(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addParameters(Map<String, String> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addParameterIfAbsent(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getBooleanParameter(String name, boolean defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getMethodParameter(String methodName, String paramDesc, String name, boolean defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getIntParameter(String name, int defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMethodParameter(String methodName, String paramDesc, String name, int defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getLongParameter(String name, long defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getMethodParameter(String methodName, String paramDesc, String name, long defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Float getFloatParameter(String name, float defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Float getMethodParameter(String methodName, String paramDesc, String name, float defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getBooleanParameter(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getIdentity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean canServe(URL refUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean protocolCompatible(String referProtocol) {
        if (MotanConstants.PROTOCOL_MOTAN2.equals(protocol) && MotanConstants.PROTOCOL_MOTAN.equals(referProtocol)) {
            // motan2 server is compatible with motan protocol client
            return true;
        }
        return ObjectUtils.equals(protocol, referProtocol);
    }

    public String toFullStr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // 包含协议、host、port、path、group
    public String toSimpleString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasParameter(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getServerPortStr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // format is :  host:port?group. for runtime info
    public String toTinyString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clearCacheInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Map<String, Number> getNumbers() {
        if (numbers == null) {
            // 允许并发重复创建
            numbers = new ConcurrentHashMap<>();
        }
        return numbers;
    }

    /**
     * because async call in client path with Async suffix,we need
     * remove Async suffix in path for subscribe.
     */
    private String removeAsyncPath(String path) {
        return MotanFrameworkUtil.removeAsyncSuffix(path);
    }
}
