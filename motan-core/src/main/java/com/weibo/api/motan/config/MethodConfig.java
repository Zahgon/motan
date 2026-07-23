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
package com.weibo.api.motan.config;

import com.weibo.api.motan.config.annotation.ConfigDesc;

public class MethodConfig extends AbstractConfig {

    private static final long serialVersionUID = -1996115906176873773L;

    // 方法名
    private String name;

    // 超时时间
    private Integer requestTimeout;

    // 失败重试次数（默认为0，不重试）
    private Integer retries;

    // 最大并发调用
    // TODO 暂未实现
    private Integer actives;

    // 参数类型（逗号分隔）
    private String argumentTypes;

    private Integer slowThreshold;

    @ConfigDesc(excluded = true)
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getRequestTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRequestTimeout(Integer requestTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getRetries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRetries(Integer retries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getActives() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setActives(Integer actives) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @ConfigDesc(excluded = true)
    public String getArgumentTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setArgumentTypes(String argumentTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getSlowThreshold() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSlowThreshold(Integer slowThreshold) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
