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
package com.weibo.api.motan.protocol.grpc;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import io.grpc.ServerServiceDefinition;
import io.grpc.netty.NettyServerBuilder;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.exception.MotanFrameworkException;
import com.weibo.api.motan.protocol.grpc.http.HttpProtocolNegotiator;
import com.weibo.api.motan.protocol.grpc.http.NettyHttpRequestHandler;
import com.weibo.api.motan.rpc.Exporter;
import com.weibo.api.motan.rpc.Provider;
import com.weibo.api.motan.rpc.URL;

/**
 * @Description GrpcServer
 * @author zhanglei
 * @date Oct 13, 2016
 */
public class GrpcServer {

    private int port;

    private MotanHandlerRegistry registry;

    private Server server;

    private Map<URL, ServerServiceDefinition> serviceDefinetions;

    private boolean init;

    private boolean shareChannel;

    private ExecutorService executor;

    private NettyHttpRequestHandler httpHandler;

    public GrpcServer(int port) {
        super();
        this.port = port;
    }

    public GrpcServer(int port, boolean shareChannel) {
        super();
        this.port = port;
        this.shareChannel = shareChannel;
    }

    public GrpcServer(int port, boolean shareChannel, ExecutorService executor) {
        super();
        this.port = port;
        this.shareChannel = shareChannel;
        this.executor = executor;
    }

    @SuppressWarnings("rawtypes")
    public void init() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    public void addExporter(Exporter<?> exporter) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void safeRelease(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
