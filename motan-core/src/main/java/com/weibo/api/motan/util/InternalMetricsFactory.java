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

import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import com.codahale.metrics.MetricRegistry;

/**
 * 生成 {@link MetricRegistry} 的工厂类。
 *
 * @author Aiden S. Zouliu
 */
public class InternalMetricsFactory {

    private static final ConcurrentMap<String, MetricRegistry> getRegistryCache;

    private static final MetricRegistry defaultMetricsRegistry;

    static {
        getRegistryCache = new ConcurrentHashMap<String, MetricRegistry>();
        getRegistryCache.put("default", defaultMetricsRegistry = new MetricRegistry());
    }

    public static MetricRegistry getRegistryInstance(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MetricRegistry getRegistryInstance(String name, String... names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MetricRegistry getRegistryInstance(Class<?> clazz, String... names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MetricRegistry getDefaultMetricsRegistry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, MetricRegistry> allRegistries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
