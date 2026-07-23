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
package com.weibo.api.motan.util;

import com.codahale.metrics.Histogram;
import com.codahale.metrics.MetricRegistry;
import com.codahale.metrics.Snapshot;
import com.weibo.api.motan.closable.Closable;
import com.weibo.api.motan.closable.ShutDownHook;
import com.weibo.api.motan.common.MotanConstants;
import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.util.StatsUtil.AccessStatus;
import org.apache.commons.lang3.StringUtils;
import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import static com.weibo.api.motan.common.MotanConstants.APPLICATION_STATISTIC;

/**
 * @author maijunsheng
 * @version 创建时间：2013-6-24
 */
public class StatsUtil {

    public static final String HISTOGRAM_NAME = MetricRegistry.name(AccessStatisticItem.class, "costTimeMillis");

    public static ScheduledExecutorService executorService = Executors.newScheduledThreadPool(1);

    public static String SEPARATE = "\\|";

    protected static ConcurrentMap<String, AccessStatisticItem> accessStatistics = new ConcurrentHashMap<>();

    protected static List<StatisticCallback> statisticCallbacks = new CopyOnWriteArrayList<>();

    protected static ScheduledFuture<?> scheduledFuture;

    static {
        scheduledFuture = executorService.scheduleAtFixedRate(new Runnable() {

            @Override
            public void run() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }, MotanConstants.STATISTIC_PEROID, MotanConstants.STATISTIC_PEROID, TimeUnit.SECONDS);
        ShutDownHook.registerShutdownHook(new Closable() {

            @Override
            public void close() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
    }

    public static void registryStatisticCallback(StatisticCallback callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void unRegistryStatisticCallback(StatisticCallback callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * callStatus: 0 is normal, 1 is bizExceptin, 2 is otherException
     *
     * @param name
     * @param currentTimeMillis
     * @param costTimeMillis
     * @param bizProcessTime
     * @param accessStatus
     */
    @Deprecated
    public static void accessStatistic(String name, long currentTimeMillis, long costTimeMillis, long bizProcessTime, AccessStatus accessStatus) {
        accessStatistic(name, URLParamType.application.getValue(), URLParamType.module.getValue(), currentTimeMillis, costTimeMillis, bizProcessTime, accessStatus);
    }

    public static void accessStatistic(String name, String application, String module, long currentTimeMillis, long costTimeMillis, long bizProcessTime, AccessStatus accessStatus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void accessStatistic(String name, String application, String module, long currentTimeMillis, long costTimeMillis, long bizProcessTime, int slowCost, AccessStatus accessStatus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AccessStatisticItem getStatisticItem(String name, long currentTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ConcurrentMap<String, AccessStatisticResult> getTotalAccessStatistic() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ConcurrentMap<String, AccessStatisticResult> getTotalAccessStatistic(int peroid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void logAccessStatistic(boolean clear) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void logMemoryStatistic() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String memoryStatistic() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void logStatisticCallback() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum AccessStatus {

        NORMAL, BIZ_EXCEPTION, OTHER_EXCEPTION
    }
}

class AccessStatisticItem {

    private String name;

    private int currentIndex;

    private AtomicInteger[] costTimes = null;

    private AtomicInteger[] bizProcessTimes = null;

    private AtomicInteger[] totalCounter = null;

    private AtomicInteger[] slowCounter = null;

    private AtomicInteger[] bizExceptionCounter = null;

    private AtomicInteger[] otherExceptionCounter = null;

    private Histogram histogram = null;

    private int length;

    public AccessStatisticItem(String name, long currentTimeMillis) {
        this(name, currentTimeMillis, MotanConstants.STATISTIC_PEROID * 2);
    }

    public AccessStatisticItem(String name, long currentTimeMillis, int length) {
        this.name = name;
        this.costTimes = initAtomicIntegerArr(length);
        this.bizProcessTimes = initAtomicIntegerArr(length);
        this.totalCounter = initAtomicIntegerArr(length);
        this.slowCounter = initAtomicIntegerArr(length);
        this.bizExceptionCounter = initAtomicIntegerArr(length);
        this.otherExceptionCounter = initAtomicIntegerArr(length);
        this.length = length;
        this.currentIndex = getIndex(currentTimeMillis, length);
        this.histogram = InternalMetricsFactory.getRegistryInstance(name).histogram(StatsUtil.HISTOGRAM_NAME);
    }

    private AtomicInteger[] initAtomicIntegerArr(int size) {
        AtomicInteger[] arrs = new AtomicInteger[size];
        for (int i = 0; i < arrs.length; i++) {
            arrs[i] = new AtomicInteger(0);
        }
        return arrs;
    }

    void statistic(long currentTimeMillis, long costTimeMillis, long bizProcessTime, int slowCost, AccessStatus accessStatus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int getIndex(long currentTimeMillis, int periodSecond) {
        return (int) ((currentTimeMillis / 1000) % periodSecond);
    }

    private void reset(int index) {
        costTimes[index].set(0);
        totalCounter[index].set(0);
        bizProcessTimes[index].set(0);
        slowCounter[index].set(0);
        bizExceptionCounter[index].set(0);
        otherExceptionCounter[index].set(0);
    }

    AccessStatisticResult getStatisticResult(long currentTimeMillis, int peroidSecond) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void clearStatistic(long currentTimeMillis, int peroidSecond) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
