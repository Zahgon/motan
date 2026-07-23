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
package com.weibo.api.motan.protocol.grpc;

import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.exception.MotanServiceException;
import com.weibo.api.motan.rpc.Request;
import com.weibo.api.motan.rpc.Response;
import com.weibo.api.motan.rpc.URL;
import io.grpc.*;
import io.grpc.ForwardingClientCall.SimpleForwardingClientCall;
import io.grpc.MethodDescriptor.MethodType;
import io.grpc.stub.ClientCalls;
import io.grpc.stub.StreamObserver;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;

/**
 * @Description GrpcClient
 * @author zhanglei
 * @date Oct 13, 2016
 */
public class GrpcClient {

    private URL url;

    private Class<?> interfaceClazz;

    private ManagedChannel channel;

    // TODO 需要配置线程池时使用
    private CallOptions callOption = CallOptions.DEFAULT;

    @SuppressWarnings("rawtypes")
    private HashMap<String, MethodDescriptor> methodDescMap;

    public GrpcClient(URL url, Class<?> interfaceClazz) {
        this.url = url;
        this.interfaceClazz = interfaceClazz;
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    public <ReqT, RespT> Response request(final Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean init() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void destroy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
