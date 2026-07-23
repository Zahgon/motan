package com.weibo.api.motan.transport.netty4;

import com.weibo.api.motan.protocol.rpc.RpcProtocolVersion;

/**
 * @author sunnights
 */
public class NettyMessage {

    private boolean isRequest;

    private long requestId;

    private byte[] data;

    private long startTime;

    private RpcProtocolVersion version;

    public NettyMessage(boolean isRequest, long requestId, byte[] data, RpcProtocolVersion version) {
        this.isRequest = isRequest;
        this.requestId = requestId;
        this.data = data;
        this.version = version;
    }

    public boolean isRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRequest(boolean request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getRequestId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRequestId(long requestId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setData(byte[] data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getStartTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStartTime(long startTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RpcProtocolVersion getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersion(RpcProtocolVersion version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
