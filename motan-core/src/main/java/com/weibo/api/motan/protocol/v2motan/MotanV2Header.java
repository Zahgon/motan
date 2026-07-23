/*
 *
 *   Copyright 2009-2016 Weibo, Inc.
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
package com.weibo.api.motan.protocol.v2motan;

import com.weibo.api.motan.exception.MotanServiceException;
import java.nio.ByteBuffer;

/**
 * Created by zhanglei28 on 2017/5/3.
 */
public class MotanV2Header {

    public static final short MAGIC = (short) 0xF1F1;

    //rpc协议版本号。motan1对应 0， motan2对应1
    private int version = 1;

    //是否心跳消息。
    private boolean heartbeat = false;

    //是否gzip压缩消息
    private boolean gzip = false;

    //是否单向消息。单向消息不需要response
    private boolean oneway = false;

    // 是否需要代理请求。motan agent使用。
    private boolean proxy = false;

    //消息类型是否是request
    private boolean request = true;

    //消息状态。最大能表示8种状态，最大值为7。 0表示正常消息，1表示异常消息。其他待扩展
    private int status = 0;

    // 消息body序列化方式，最大支持32种方式，最大值31。0 hessian、1 grpc-pb、2 json、3 msgpack、4 hprose、5 pb、6 simple、7 grpc-pb-json
    private int serialize = 1;

    private long requestId;

    public int getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersion(int version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHeartbeat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHeartbeat(boolean heartbeat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isGzip() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGzip(boolean gzip) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOneway() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOneway(boolean oneway) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isProxy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProxy(boolean proxy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRequest(boolean request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStatus(int status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSerialize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSerialize(int serialize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getRequestId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRequestId(long requestId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] toBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MotanV2Header buildHeader(byte[] headerBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static enum MessageStatus {

        NORMAL(0), EXCEPTION(1);

        private final int status;

        private MessageStatus(int status) {
            this.status = status;
        }

        public int getStatus() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
