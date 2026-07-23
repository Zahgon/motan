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

import com.weibo.api.motan.log.DefaultLogService;
import com.weibo.api.motan.log.LogService;

/**
 * @author maijunsheng
 * @author zhanglei
 */
public class LoggerUtil {

    // 可以通过设置为不同logservice控制log行为。
    private static LogService logService = new DefaultLogService();

    public static boolean isTraceEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isDebugEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isWarnEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isErrorEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isStatsEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void trace(String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void debug(String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void debug(String format, Object... argArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void debug(String msg, Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void info(String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void info(String format, Object... argArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void info(String msg, Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void warn(String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void warn(String format, Object... argArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void warn(String msg, Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void error(String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void error(String format, Object... argArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void error(String msg, Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void accessLog(String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void accessStatsLog(String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void accessStatsLog(String format, Object... argArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void accessProfileLog(String format, Object... argArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogService getLogService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setLogService(LogService logService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
