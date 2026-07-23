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
package com.weibo.api.motan.protocol.grpc.http;

import io.grpc.netty.ProtocolNegotiator;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.handler.codec.http.HttpMessage;
import io.netty.handler.codec.http.HttpObjectAggregator;
import io.netty.handler.codec.http.HttpRequestDecoder;
import io.netty.handler.codec.http.HttpResponseEncoder;
import io.netty.handler.codec.http2.Http2ConnectionHandler;
import io.netty.handler.stream.ChunkedWriteHandler;
import io.netty.util.AsciiString;

/**
 * @Description HttpProtocolNegotiator process http2.0 request or http1.1 for json request
 * @author zhanglei
 * @date Oct 20, 2016
 */
public class HttpProtocolNegotiator implements ProtocolNegotiator {

    NettyHttpRequestHandler httpHandler;

    public HttpProtocolNegotiator(NettyHttpRequestHandler httpHandler) {
        super();
        this.httpHandler = httpHandler;
    }

    @Override
    public Handler newHandler(Http2ConnectionHandler handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    class HttpAdapter extends ChannelInboundHandlerAdapter implements Handler {

        private Http2ConnectionHandler handler;

        private int maxContentLength = 1024 * 1024 * 64;

        public HttpAdapter(Http2ConnectionHandler handler) {
            super();
            this.handler = handler;
        }

        @Override
        public AsciiString scheme() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getMaxContentLength() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setMaxContentLength(int maxContentLength) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    class Http2Validator extends HttpRequestDecoder {

        private static final String HTTP2 = "HTTP/2.0";

        private boolean isHttp2 = false;

        @Override
        protected HttpMessage createMessage(String[] initialLine) throws Exception {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isHttp2() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
