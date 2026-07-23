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
package com.weibo.api.motan.registry.support.command;

import java.util.List;

public class RpcCommand {

    private List<ClientCommand> clientCommandList;

    public void sort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class ClientCommand {

        private Integer index;

        private String version;

        private String dc;

        // 0:流控，1：降级，2：开关
        private Integer commandType;

        private String pattern;

        private List<String> mergeGroups;

        // 路由规则，当有多个匹配时，按顺序依次过滤结果
        private List<String> routeRules;

        private String remark;

        public Integer getIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setIndex(Integer index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getVersion() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setVersion(String version) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getDc() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setDc(String dc) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getPattern() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setPattern(String pattern) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<String> getMergeGroups() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setMergeGroups(List<String> mergeGroups) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<String> getRouteRules() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setRouteRules(List<String> routeRules) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getRemark() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setRemark(String remark) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Integer getCommandType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setCommandType(Integer commandType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public List<ClientCommand> getClientCommandList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setClientCommandList(List<ClientCommand> clientCommandList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class ServerCommand {
    }
}
