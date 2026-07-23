package com.weibo.api.motan.registry.consul;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import com.weibo.api.motan.registry.consul.client.MotanConsulClient;
import com.weibo.api.motan.util.ConcurrentHashSet;
import com.weibo.api.motan.util.LoggerUtil;
import com.weibo.api.motan.util.MotanSwitcherUtil;

/**
 * consul 心跳管理类。 rpc服务把需要设置passing状态的serviceid注册到此类，
 * 此类会定时对注册的serviceid设置passing状态（实际是对servcieid对应对checkid设置passing状态），
 * 从而完成servivce的心跳。
 * 开关开启后会进行心跳，开关关闭则停止心跳。
 *
 * @author zhanglei
 */
public class ConsulHeartbeatManager {

    private MotanConsulClient client;

    // 所有需要进行心跳的serviceid.
    private ConcurrentHashSet<String> serviceIds = new ConcurrentHashSet<String>();

    private ThreadPoolExecutor jobExecutor;

    private ScheduledExecutorService heartbeatExecutor;

    // 上一次心跳开关的状态
    private boolean lastHeartBeatSwitcherStatus = false;

    private volatile boolean currentHeartBeatSwitcherStatus = false;

    // 开关检查次数。
    private int switcherCheckTimes = 0;

    public ConsulHeartbeatManager(MotanConsulClient client) {
        this.client = client;
        heartbeatExecutor = Executors.newSingleThreadScheduledExecutor();
        ArrayBlockingQueue<Runnable> workQueue = new ArrayBlockingQueue<Runnable>(10000);
        jobExecutor = new ThreadPoolExecutor(5, 30, 30 * 1000, TimeUnit.MILLISECONDS, workQueue);
    }

    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 判断心跳开关状态是否改变，如果心跳开关改变则更新lastHeartBeatSwitcherStatus为最新状态
     *
     * @param switcherStatus
     * @return
     */
    private boolean isSwitcherChange(boolean switcherStatus) {
        boolean ret = false;
        if (switcherStatus != lastHeartBeatSwitcherStatus) {
            ret = true;
            lastHeartBeatSwitcherStatus = switcherStatus;
            LoggerUtil.info("heartbeat switcher change to " + switcherStatus);
        }
        return ret;
    }

    protected void processHeartbeat(boolean isPass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addHeartbeatServcieId(String serviceid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeHeartbeatServiceId(String serviceid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // 检查心跳开关是否打开
    private boolean isHeartbeatOpen() {
        return currentHeartBeatSwitcherStatus;
    }

    public void setHeartbeatOpen(boolean open) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    class HeartbeatJob implements Runnable {

        private String serviceid;

        private boolean isPass;

        public HeartbeatJob(String serviceid, boolean isPass) {
            super();
            this.serviceid = serviceid;
            this.isPass = isPass;
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public void setClient(MotanConsulClient client) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
