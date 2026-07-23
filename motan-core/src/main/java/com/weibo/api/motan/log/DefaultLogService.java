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
package com.weibo.api.motan.log;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DefaultLogService implements LogService {

    private static Logger trace = LoggerFactory.getLogger("trace");

    private static Logger debug = LoggerFactory.getLogger("debug");

    private static Logger info = LoggerFactory.getLogger("info");

    private static Logger warn = LoggerFactory.getLogger("warn");

    private static Logger error = LoggerFactory.getLogger("error");

    private static Logger access = LoggerFactory.getLogger("accessLog");

    private static Logger serviceStats = LoggerFactory.getLogger("serviceStatsLog");

    private static Logger profileLogger = LoggerFactory.getLogger("profile");

    public void trace(String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trace(String format, Object... argArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void debug(String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void debug(String format, Object... argArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void debug(String msg, Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void info(String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void info(String format, Object... argArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void info(String msg, Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void warn(String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void warn(String format, Object... argArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void warn(String msg, Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void error(String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void error(String format, Object... argArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void error(String msg, Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void accessLog(String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void accessStatsLog(String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void accessStatsLog(String format, Object... argArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void accessProfileLog(String format, Object... argArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isTraceEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isDebugEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isInfoEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isWarnEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isErrorEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isStatsEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
