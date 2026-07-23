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
package com.weibo.api.motan.filter;

import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.core.extension.Activation;
import com.weibo.api.motan.core.extension.SpiMeta;
import com.weibo.api.motan.exception.MotanBizException;
import com.weibo.api.motan.exception.MotanFrameworkException;
import com.weibo.api.motan.rpc.*;
import com.weibo.api.motan.util.ReflectUtil;
import org.apache.commons.lang3.StringUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicLong;

/**
 * mock serivce。测试场景使用
 */
@SpiMeta(name = "mock")
@Activation(sequence = 100)
public class ServiceMockFilter implements Filter {

    private static String RETURN_PREFIX = "return";

    private static ConcurrentHashMap<String, MockInfo> mockServices = new ConcurrentHashMap<String, MockInfo>();

    public static boolean isDefault(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static MockInfo getServiceStat(URL url) {
        MockInfo info = mockServices.get(url.getIdentity());
        if (info == null) {
            info = new MockInfo(url);
            mockServices.putIfAbsent(url.getIdentity(), info);
            info = mockServices.get(url.getIdentity());
        }
        return info;
    }

    @Override
    public Response filter(Caller<?> caller, Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Object invoke(Object clz, Method method, Object[] args, MockInfo info) throws InterruptedException, InvocationTargetException, IllegalAccessException {
        info.callNum.addAndGet(1);
        long sleepTime = caclSleepTime(info);
        Thread.sleep(sleepTime);
        return method.invoke(clz, args);
    }

    // Sleep invoke based on SLA
    private long caclSleepTime(MockInfo info) {
        double rMean = info.totalSleepTime.doubleValue() / info.callNum.get();
        long sleepTime;
        int n = ThreadLocalRandom.current().nextInt(1000);
        long delta = (long) (rMean - info.mean + 1);
        if (n < 900) {
            sleepTime = info.p90;
        } else if (900 <= n && n < 990) {
            sleepTime = info.p99;
        } else if (990 <= n && n < 999) {
            sleepTime = info.p999;
        } else {
            sleepTime = info.p999 + 1;
        }
        // Use 0ms to offset the mean time.
        sleepTime = delta > 0 ? 0 : sleepTime;
        info.totalSleepTime.addAndGet(sleepTime);
        // Throw runtimeException when errorRate is defined.
        if (info.errorRate != 0) {
            int rate = 1;
            while (info.errorRate * rate < 1) {
                rate *= 10;
            }
            if (ThreadLocalRandom.current().nextInt(rate) == 1) {
                throw new RuntimeException();
            }
        }
        return sleepTime;
    }

    public Object parseMockValue(String mock) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object parseMockValue(String mock, Type[] returnTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class MockInfo {

        private long mean;

        private long p90;

        private long p99;

        private long p999;

        private double errorRate;

        private AtomicLong callNum = new AtomicLong(0);

        private AtomicLong totalSleepTime = new AtomicLong(0);

        public MockInfo(URL url) {
            mean = Long.valueOf(url.getParameter(URLParamType.mean.getName(), URLParamType.mean.getValue()));
            p90 = Long.valueOf(url.getParameter(URLParamType.p90.getName(), URLParamType.p90.getValue()));
            p99 = Long.valueOf(url.getParameter(URLParamType.p99.getName(), URLParamType.p99.getValue()));
            p999 = Long.valueOf(url.getParameter(URLParamType.p999.getName(), URLParamType.p999.getValue()));
            errorRate = Double.valueOf(url.getParameter(URLParamType.errorRate.getName(), URLParamType.errorRate.getValue()));
        }
    }
}
