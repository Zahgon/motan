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

import com.weibo.api.motan.common.MotanConstants;
import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.config.ProtocolConfig;
import com.weibo.api.motan.config.RegistryConfig;
import com.weibo.api.motan.rpc.*;
import com.weibo.api.motan.switcher.Switcher;
import org.apache.commons.lang3.StringUtils;
import java.util.Map;

/**
 * 提供框架内部一些约定处理
 *
 * @author maijunsheng
 * @version 创建时间：2013-6-4
 */
public class MotanFrameworkUtil {

    private static Switcher MOTAN_TRACE_INFO_SW = null;

    static {
        if (MotanSwitcherUtil.canHoldSwitcher()) {
            MOTAN_TRACE_INFO_SW = MotanSwitcherUtil.getOrInitSwitcher(MotanConstants.MOTAN_TRACE_INFO_SWITCHER, false);
        } else {
            MotanSwitcherUtil.switcherIsOpenWithDefault(MotanConstants.MOTAN_TRACE_INFO_SWITCHER, false);
        }
    }

    /**
     * 目前根据 group/interface/version 来唯一标示一个服务
     *
     * @param request
     * @return
     */
    public static String getServiceKey(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getGroupFromRequest(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getVersionFromRequest(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getRemoteIpFromRequest(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getValueFromRequest(Request request, String key, String defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getServiceKey(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getProtocolKey(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toString(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toStringWithRemoteIp(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getFullMethodString(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getGroupMethodString(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getModuleOrGroup(Map<String, String> map, String defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean checkIfCanShareServiceChannel(URL source, URL target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean checkIfCanShallClientChannel(URL source, URL target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * serviceKey: group/interface/version
     *
     * @param group
     * @param interfaceName
     * @param version
     * @return
     */
    private static String getServiceKey(String group, String interfaceName, String version) {
        return group + MotanConstants.PATH_SEPARATOR + interfaceName + MotanConstants.PATH_SEPARATOR + version;
    }

    public static ProtocolConfig getDefaultProtocolConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RegistryConfig getDefaultRegistryConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String removeAsyncSuffix(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DefaultResponse buildErrorResponse(Request request, Exception e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DefaultResponse buildErrorResponse(long requestId, byte version, Exception e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void logEvent(Request request, String event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void logEvent(Request request, String event, long time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void logEvent(Response response, String event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void logEvent(Response response, String event, long time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
