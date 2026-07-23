/*
 *
 *   Copyright 2009-2024 Weibo, Inc.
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
package com.weibo.api.motan.filter;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.weibo.api.motan.common.MotanConstants;
import com.weibo.api.motan.core.extension.Activation;
import com.weibo.api.motan.core.extension.ExtensionLoader;
import com.weibo.api.motan.core.extension.SpiMeta;
import com.weibo.api.motan.exception.MotanServiceException;
import com.weibo.api.motan.rpc.Caller;
import com.weibo.api.motan.rpc.Provider;
import com.weibo.api.motan.rpc.Request;
import com.weibo.api.motan.rpc.Response;
import com.weibo.api.motan.util.LoggerUtil;
import com.weibo.api.motan.util.MotanFrameworkUtil;
import org.apache.commons.lang3.StringUtils;
import java.util.regex.Pattern;

/**
 * @author zhanglei28
 */
@SpiMeta(name = "globalDynamicFilter")
@Activation(sequence = 25, key = { MotanConstants.NODE_TYPE_SERVICE, MotanConstants.NODE_TYPE_REFERER })
public class GlobalDynamicFilter implements Filter {

    // only supports globally unique dynamic filter。
    private static volatile ConditionFilter dynamicFilter;

    @Override
    public Response filter(Caller<?> caller, Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Allow to set null to remove the filter.
    public static synchronized ConditionFilter setDynamicFilter(ConditionFilter conditionFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ConditionFilter getDynamicFilter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class ConditionFilter implements Filter {

        private final Filter innerFilter;

        private final Condition condition;

        private final String filterName;

        private final String conditionString;

        public ConditionFilter(String filterName, String conditionString) {
            if (StringUtils.isBlank(filterName)) {
                throw new MotanServiceException("filter is null");
            }
            Filter filter = ExtensionLoader.getExtensionLoader(Filter.class).getExtension(filterName);
            this.filterName = filterName;
            this.conditionString = conditionString;
            this.innerFilter = filter;
            if (StringUtils.isNotBlank(conditionString)) {
                this.condition = GlobalDynamicFilter.Condition.build(conditionString);
            } else {
                this.condition = null;
            }
        }

        @Override
        public Response filter(Caller<?> caller, Request request) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public JSONObject toJson() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class Condition {

        public static final String SIDE_SERVER = "server";

        public static final String SIDE_CLIENT = "client";

        // server/client. when the field is empty, it means no limit
        private String side;

        // regular expression matching
        private String service;

        // regular expression matching
        private String method;

        // prefix matching
        private String ip;

        private Pattern servicePattern;

        private Pattern methodPattern;

        // build condition from json string
        public static Condition build(String jsonString) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Condition() {
        }

        public Condition(String side, String service, String method, String ip) {
            this.side = side;
            this.service = service;
            this.method = method;
            this.ip = ip;
            servicePattern = StringUtils.isBlank(service) ? null : Pattern.compile(service);
            methodPattern = StringUtils.isBlank(method) ? null : Pattern.compile(method);
        }

        // Returns true if the condition is matched, otherwise returns false
        public boolean match(Caller<?> caller, Request request) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getSide() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setSide(String side) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getService() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setService(String service) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getMethod() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setMethod(String method) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getIp() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setIp(String ip) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
