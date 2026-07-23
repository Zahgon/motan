/*
 * Copyright 2009-2016 Weibo, Inc.
 * 
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except
 * in compliance with the License. You may obtain a copy of the License at
 * 
 * http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software distributed under the License
 * is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express
 * or implied. See the License for the specific language governing permissions and limitations under
 * the License.
 */
package com.weibo.api.motan.filter;

import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.core.extension.SpiMeta;
import com.weibo.api.motan.exception.MotanErrorMsgConstant;
import com.weibo.api.motan.exception.MotanServiceException;
import com.weibo.api.motan.rpc.*;
import com.weibo.api.motan.util.LoggerUtil;
import com.weibo.api.motan.util.MotanFrameworkUtil;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @Description threadProtected filter, only for server end. when totalcount greater than
 *              totalLimit, the single method request count can not over methodLimit.
 * @author zhanglei
 * @date Nov 15, 2016
 */
@SpiMeta(name = "threadProtected")
public class ThreadProtectedFilter implements InitializableFilter {

    protected static ConcurrentHashMap<String, AtomicInteger> portTotalMap = new ConcurrentHashMap<String, AtomicInteger>();

    protected ConcurrentHashMap<String, AtomicInteger> methodMap = new ConcurrentHashMap<String, AtomicInteger>();

    protected AtomicInteger totalCount;

    protected int maxThread;

    protected int totalLimit;

    protected int methodLimit;

    protected boolean isProvider = false;

    @Override
    public Response filter(Caller<?> caller, Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Response reject(String method, int requestCounter, int totalCounter) {
        DefaultResponse response = new DefaultResponse();
        MotanServiceException exception = new MotanServiceException("ThreadProtectedFilter reject request: request_counter=" + requestCounter + " total_counter=" + totalCounter + " max_thread=" + maxThread, MotanErrorMsgConstant.SERVICE_REJECT, false);
        response.setException(exception);
        LoggerUtil.error("ThreadProtectedFilter reject request: request_method=" + method + " request_counter=" + requestCounter + " =" + totalCounter + " max_thread=" + maxThread);
        return response;
    }

    @Override
    public void init(Caller<?> caller) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
