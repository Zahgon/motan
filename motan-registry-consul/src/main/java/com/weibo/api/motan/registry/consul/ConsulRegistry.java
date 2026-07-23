package com.weibo.api.motan.registry.consul;

import com.weibo.api.motan.closable.Closable;
import com.weibo.api.motan.closable.ShutDownHook;
import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.registry.consul.client.MotanConsulClient;
import com.weibo.api.motan.registry.support.command.CommandFailbackRegistry;
import com.weibo.api.motan.registry.support.command.CommandListener;
import com.weibo.api.motan.registry.support.command.ServiceListener;
import com.weibo.api.motan.rpc.URL;
import com.weibo.api.motan.util.LoggerUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class ConsulRegistry extends CommandFailbackRegistry implements Closable {

    private MotanConsulClient client;

    private ConsulHeartbeatManager heartbeatManager;

    private int lookupInterval;

    // service local cache. key: group, value: <service interface name, url list>
    private ConcurrentHashMap<String, ConcurrentHashMap<String, List<URL>>> serviceCache = new ConcurrentHashMap<String, ConcurrentHashMap<String, List<URL>>>();

    // command local cache. key: group, value: command content
    private ConcurrentHashMap<String, String> commandCache = new ConcurrentHashMap<String, String>();

    // record lookup service thread, insure each group start only one thread, <group, lastConsulIndexId>
    private ConcurrentHashMap<String, Long> lookupGroupServices = new ConcurrentHashMap<String, Long>();

    // record lookup command thread, <group, command>
    // TODO: 2016/6/17 change value to consul index
    private ConcurrentHashMap<String, String> lookupGroupCommands = new ConcurrentHashMap<String, String>();

    // TODO: 2016/6/17 clientUrl support multiple listener
    // record subscribers service callback listeners, listener was called when corresponding service changes
    private ConcurrentHashMap<String, ConcurrentHashMap<URL, ServiceListener>> serviceListeners = new ConcurrentHashMap<String, ConcurrentHashMap<URL, ServiceListener>>();

    // record subscribers command callback listeners, listener was called when corresponding command changes
    private ConcurrentHashMap<String, ConcurrentHashMap<URL, CommandListener>> commandListeners = new ConcurrentHashMap<String, ConcurrentHashMap<URL, CommandListener>>();

    private ThreadPoolExecutor notifyExecutor;

    public ConsulRegistry(URL url, MotanConsulClient client) {
        super(url);
        this.client = client;
        heartbeatManager = new ConsulHeartbeatManager(client);
        heartbeatManager.start();
        lookupInterval = getUrl().getIntParameter(URLParamType.registrySessionTimeout.getName(), ConsulConstants.DEFAULT_LOOKUP_INTERVAL);
        ArrayBlockingQueue<Runnable> workQueue = new ArrayBlockingQueue<Runnable>(20000);
        notifyExecutor = new ThreadPoolExecutor(10, 30, 30 * 1000, TimeUnit.MILLISECONDS, workQueue);
        ShutDownHook.registerShutdownHook(this);
        LoggerUtil.info("ConsulRegistry init finish.");
    }

    public ConcurrentHashMap<String, ConcurrentHashMap<URL, ServiceListener>> getServiceListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConcurrentHashMap<String, ConcurrentHashMap<URL, CommandListener>> getCommandListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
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
    protected void doAvailable(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void doUnavailable(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void subscribeService(URL url, ServiceListener serviceListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * if new group registed, start a new lookup thread
     * each group start a lookup thread to discover service
     *
     * @param url
     */
    private void startListenerThreadIfNewService(URL url) {
        String group = url.getGroup();
        if (!lookupGroupServices.containsKey(group)) {
            Long value = lookupGroupServices.putIfAbsent(group, 0L);
            if (value == null) {
                ServiceLookupThread lookupThread = new ServiceLookupThread(group);
                lookupThread.setDaemon(true);
                lookupThread.start();
            }
        }
    }

    private void addServiceListener(URL url, ServiceListener serviceListener) {
        String service = ConsulUtils.getUrlClusterInfo(url);
        ConcurrentHashMap<URL, ServiceListener> map = serviceListeners.get(service);
        if (map == null) {
            serviceListeners.putIfAbsent(service, new ConcurrentHashMap<URL, ServiceListener>());
            map = serviceListeners.get(service);
        }
        synchronized (map) {
            map.put(url, serviceListener);
        }
    }

    @Override
    protected void subscribeCommand(URL url, CommandListener commandListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void startListenerThreadIfNewCommand(URL url) {
        String group = url.getGroup();
        if (!lookupGroupCommands.containsKey(group)) {
            String command = lookupGroupCommands.putIfAbsent(group, "");
            if (command == null) {
                CommandLookupThread lookupThread = new CommandLookupThread(group);
                lookupThread.setDaemon(true);
                lookupThread.start();
            }
        }
    }

    private void addCommandListener(URL url, CommandListener commandListener) {
        String group = url.getGroup();
        ConcurrentHashMap<URL, CommandListener> map = commandListeners.get(group);
        if (map == null) {
            commandListeners.putIfAbsent(group, new ConcurrentHashMap<URL, CommandListener>());
            map = commandListeners.get(group);
        }
        synchronized (map) {
            map.put(url, commandListener);
        }
    }

    @Override
    protected void unsubscribeService(URL url, ServiceListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void unsubscribeCommand(URL url, CommandListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected List<URL> discoverService(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String discoverCommand(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ConcurrentHashMap<String, List<URL>> lookupServiceUpdate(String group) {
        ConcurrentHashMap<String, List<URL>> groupUrls = new ConcurrentHashMap<String, List<URL>>();
        Long lastConsulIndexId = lookupGroupServices.get(group) == null ? 0l : lookupGroupServices.get(group);
        ConsulResponse<List<ConsulService>> response = lookupConsulService(group, lastConsulIndexId);
        if (response != null) {
            List<ConsulService> services = response.getValue();
            if (services != null && !services.isEmpty() && response.getConsulIndex() > lastConsulIndexId) {
                for (ConsulService service : services) {
                    try {
                        URL url = ConsulUtils.buildUrl(service);
                        String cluster = ConsulUtils.getUrlClusterInfo(url);
                        List<URL> urlList = groupUrls.get(cluster);
                        if (urlList == null) {
                            urlList = new ArrayList<URL>();
                            groupUrls.put(cluster, urlList);
                        }
                        urlList.add(url);
                    } catch (Exception e) {
                        LoggerUtil.error("convert consul service to url fail! service:" + service, e);
                    }
                }
                lookupGroupServices.put(group, response.getConsulIndex());
                return groupUrls;
            } else {
                LoggerUtil.info(group + " no need update, lastIndex:" + lastConsulIndexId);
            }
        }
        return groupUrls;
    }

    private String lookupCommandUpdate(String group) {
        String command = client.lookupCommand(group);
        lookupGroupCommands.put(group, command);
        return command;
    }

    /**
     * directly fetch consul service data.
     *
     * @param serviceName
     * @return ConsulResponse or null
     */
    private ConsulResponse<List<ConsulService>> lookupConsulService(String serviceName, Long lastConsulIndexId) {
        ConsulResponse<List<ConsulService>> response = client.lookupHealthService(ConsulUtils.convertGroupToServiceName(serviceName), lastConsulIndexId);
        return response;
    }

    /**
     * update service cache of the group.
     * update local cache when service list changed,
     * if need notify, notify service
     *
     * @param group
     * @param groupUrls
     * @param needNotify
     */
    private void updateServiceCache(String group, ConcurrentHashMap<String, List<URL>> groupUrls, boolean needNotify) {
        if (groupUrls != null && !groupUrls.isEmpty()) {
            ConcurrentHashMap<String, List<URL>> groupMap = serviceCache.get(group);
            if (groupMap == null) {
                serviceCache.put(group, groupUrls);
            }
            for (Map.Entry<String, List<URL>> entry : groupUrls.entrySet()) {
                boolean change = true;
                if (groupMap != null) {
                    List<URL> oldUrls = groupMap.get(entry.getKey());
                    List<URL> newUrls = entry.getValue();
                    if (newUrls == null || newUrls.isEmpty() || ConsulUtils.isSame(entry.getValue(), oldUrls)) {
                        change = false;
                    } else {
                        groupMap.put(entry.getKey(), newUrls);
                    }
                }
                if (change && needNotify) {
                    notifyExecutor.execute(new NotifyService(entry.getKey(), entry.getValue()));
                    LoggerUtil.info("motan service notify-service: " + entry.getKey());
                    StringBuilder sb = new StringBuilder();
                    for (URL url : entry.getValue()) {
                        sb.append(url.getUri()).append(";");
                    }
                    LoggerUtil.info("consul notify urls:" + sb.toString());
                }
            }
        }
    }

    /**
     * update command cache of the group.
     * update local cache when command changed,
     * if need notify, notify command
     *
     * @param group
     * @param command
     * @param needNotify
     */
    private void updateCommandCache(String group, String command, boolean needNotify) {
        String oldCommand = commandCache.get(group);
        if (!command.equals(oldCommand)) {
            commandCache.put(group, command);
            if (needNotify) {
                notifyExecutor.execute(new NotifyCommand(group, command));
                LoggerUtil.info(String.format("command data change: group=%s, command=%s: ", group, command));
            }
        } else {
            LoggerUtil.info(String.format("command data not change: group=%s, command=%s: ", group, command));
        }
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private class ServiceLookupThread extends Thread {

        private String group;

        public ServiceLookupThread(String group) {
            this.group = group;
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private class CommandLookupThread extends Thread {

        private String group;

        public CommandLookupThread(String group) {
            this.group = group;
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private class NotifyService implements Runnable {

        private String service;

        private List<URL> urls;

        public NotifyService(String service, List<URL> urls) {
            this.service = service;
            this.urls = urls;
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private class NotifyCommand implements Runnable {

        private String group;

        private String command;

        public NotifyCommand(String group, String command) {
            this.group = group;
            this.command = command;
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
