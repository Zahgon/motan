/*
 *
 *   Copyright 2009-2016 Weibo, Inc.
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
package com.weibo.api.motan.registry.weibomesh;

import com.weibo.api.motan.closable.ShutDownHook;
import com.weibo.api.motan.common.MotanConstants;
import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.core.DefaultThreadFactory;
import com.weibo.api.motan.core.StandardThreadExecutor;
import com.weibo.api.motan.core.extension.ExtensionLoader;
import com.weibo.api.motan.registry.NotifyListener;
import com.weibo.api.motan.registry.Registry;
import com.weibo.api.motan.registry.RegistryFactory;
import com.weibo.api.motan.registry.support.AbstractRegistry;
import com.weibo.api.motan.rpc.URL;
import com.weibo.api.motan.transport.Client;
import com.weibo.api.motan.transport.EndpointFactory;
import com.weibo.api.motan.transport.HeartbeatFactory;
import com.weibo.api.motan.util.CollectionUtil;
import com.weibo.api.motan.util.LoggerUtil;
import com.weibo.api.motan.util.MotanSwitcherUtil;
import com.weibo.api.motan.util.UrlUtils;
import org.apache.commons.lang3.StringUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * @author zhanglei28
 * @date 2021/2/26.
 */
public class MeshRegistry extends AbstractRegistry {

    //设置mesh管理端口的环境变量名
    public static final String MESH_MPORT_ENV_NAME = "MESH_MPORT";

    //设置mesh传输端口的环境变量名
    public static final String MESH_PORT_ENV_NAME = "MESH_PORT";

    public static final int DEFAULT_MESH_PORT = getIntFromEnv(MESH_PORT_ENV_NAME, 9981);

    public static final int DEFAULT_MESH_MANAGE_PORT = getIntFromEnv(MESH_MPORT_ENV_NAME, 8002);

    public static final int DEFAULT_HEALTH_CHECK_RETRY = 2;

    public static final String MESH_REGISTRY_SWITCHER_NAME = "motan.weibomesh.registry.enable";

    public static final String MESH_REGISTRY_HEALTH_CHECK_SWITCHER_NAME = "motan.weibomesh.registry.healthcheck.enable";

    public static final String MESH_PARAM_COPY = "copy";

    public static final String MESH_REGISTER_URL = "/registry/register";

    public static final String MESH_UNREGISTER_URL = "/registry/unregister";

    public static final String MESH_SUBSCRIBE_URL = "/registry/subscribe";

    public static final String MESH_PROXY_REGISTRY_KEY = "proxyRegistry";

    private static final String DEFAULT_HEALTH_CHECK_TIMEOUT = "3000";

    protected static final long DEFAULT_CHECK_PERIOD_MILLISECONDS = 5000;

    protected static StandardThreadExecutor executor = new StandardThreadExecutor(5, 30, 500, new DefaultThreadFactory("MeshRegistry", true));

    // port receive manage request
    private int meshMPort;

    // 是否支持注册中心backup，如果不支持则所有动态能力失效。
    private boolean canBackup = false;

    // 是否启动动态注册、订阅能力
    private boolean dynamic = false;

    // for mesh manage
    private MeshTransport meshTransport;

    // for health check
    private Client heartbeatClient;

    private HeartbeatFactory heartbeatFactory;

    // mesh 是否可用。会根据mesh探活情况改变。
    private transient boolean meshAvailable = true;

    //当前是否在使用mesh。受开关状态和available状态影响。
    private transient boolean useMesh = true;

    // mesh registry的数量应该不会多，探测线程池先按实例维度。
    private ScheduledExecutorService healthCheckExecutor = Executors.newScheduledThreadPool(1);

    public void setProxyRegistry(Registry proxyRegistry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Registry getProxyRegistry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Registry proxyRegistry;

    private ConcurrentHashMap<URL, MeshRegistryListener> subscribeUrlMap = new ConcurrentHashMap<>();

    static {
        MotanSwitcherUtil.switcherIsOpenWithDefault(MESH_REGISTRY_SWITCHER_NAME, getDefaultSwitcherValue(MESH_REGISTRY_SWITCHER_NAME, true));
        MotanSwitcherUtil.switcherIsOpenWithDefault(MESH_REGISTRY_HEALTH_CHECK_SWITCHER_NAME, getDefaultSwitcherValue(MESH_REGISTRY_HEALTH_CHECK_SWITCHER_NAME, true));
    }

    public MeshRegistry(URL url, MeshTransport meshTransport) {
        super(url);
        this.meshTransport = meshTransport;
        initMeshInfo();
        initProxyRegistry();
        initSwitcher();
        // 依赖canBackup状态，最后进行
        initHealthCheck();
    }

    @Override
    protected void doRegister(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void doUnregister(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void doSubscribe(URL url, NotifyListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void doUnsubscribe(URL url, NotifyListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected List<URL> doDiscover(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void doAvailable(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void doUnavailable(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void doManageRequestToMesh(String manageUrl, URL url, int retry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param params
     * @param force  是否强制覆盖同名参数。true：强制覆盖同名参数。false：参数不存在时补充
     * @param keys   参数名
     */
    private void addRegistryParams(Map<String, String> params, boolean force, String... keys) {
        for (String key : keys) {
            String value = getUrl().getParameter(key);
            if (StringUtils.isNotBlank(value)) {
                if (force || StringUtils.isEmpty(params.get(key))) {
                    // 没有同名参数时补充registry默认值
                    params.put(key, value);
                }
            }
        }
    }

    protected void initMeshInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void initProxyRegistry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // client侧
    protected synchronized void enableMesh(boolean enable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // server侧
    protected synchronized void enableMeshService(boolean enable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUseMesh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // for test
    public void setUseMesh(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void notifyAll(boolean useMesh) {
        LoggerUtil.info("MeshRegistry will notify，useMesh:" + useMesh + ", mesh switcher:" + MotanSwitcherUtil.isOpen(MESH_REGISTRY_SWITCHER_NAME) + ", mesh available:" + meshAvailable);
        for (MeshRegistryListener listener : subscribeUrlMap.values()) {
            listener.doNotify(useMesh);
        }
    }

    protected void initSwitcher() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void initHealthCheck() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void healthCheck() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean getDefaultSwitcherValue(String name, boolean defaultValue) {
        boolean value = defaultValue;
        String envValue = System.getenv(name);
        if (StringUtils.isNotBlank(envValue)) {
            value = Boolean.parseBoolean(envValue);
            LoggerUtil.info("mesh registry switcher:" + name + " default value will be " + value + ", env value:" + envValue);
        }
        return value;
    }

    static int getIntFromEnv(String key, int defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
