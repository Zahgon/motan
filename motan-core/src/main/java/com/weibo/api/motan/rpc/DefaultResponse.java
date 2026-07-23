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
package com.weibo.api.motan.rpc;

import com.weibo.api.motan.exception.MotanBizException;
import com.weibo.api.motan.exception.MotanServiceException;
import com.weibo.api.motan.protocol.rpc.RpcProtocolVersion;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/**
 * Response received via rpc.
 *
 * @author fishermen
 * @version V1.0 created at: 2013-5-16
 */
public class DefaultResponse implements Response, Traceable, Callbackable, Serializable {

    private static final long serialVersionUID = 4281186647291615871L;

    private Object value;

    private Exception exception;

    private long requestId;

    private long processTime;

    private int timeout;

    // rpc协议版本兼容时可以回传一些额外的信息
    private Map<String, String> attachments;

    private byte rpcProtocolVersion = RpcProtocolVersion.VERSION_1.getVersion();

    // default serialization is hessian2
    private int serializeNumber = 0;

    private TraceableContext traceableContext = new TraceableContext();

    private Callbackable callbackHolder = new DefaultCallbackHolder();

    public DefaultResponse() {
    }

    public DefaultResponse(long requestId) {
        this.requestId = requestId;
    }

    // for client end. Blocking to get value or throw exception
    public DefaultResponse(Response response) {
        this.value = response.getValue();
        this.exception = response.getException();
        this.requestId = response.getRequestId();
        this.processTime = response.getProcessTime();
        this.timeout = response.getTimeout();
        this.rpcProtocolVersion = response.getRpcProtocolVersion();
        this.serializeNumber = response.getSerializeNumber();
        this.attachments = response.getAttachments();
        updateTraceableContextFromResponse(response);
    }

    public DefaultResponse(Object value) {
        this.value = value;
    }

    public DefaultResponse(Object value, long requestId) {
        this.value = value;
        this.requestId = requestId;
    }

    public static DefaultResponse fromServerEndResponseFuture(ResponseFuture responseFuture) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValue(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Exception getException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setException(Exception exception) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getRequestId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRequestId(long requestId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getProcessTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setProcessTime(long time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, String> getAttachments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAttachments(Map<String, String> attachments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setAttachment(String key, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte getRpcProtocolVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setRpcProtocolVersion(byte rpcProtocolVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setSerializeNumber(int number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getSerializeNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addFinishCallback(Runnable runnable, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onFinish() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TraceableContext getTraceableContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Callbackable getCallbackHolder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // only for constructor
    private void updateTraceableContextFromResponse(Response response) {
        if (response instanceof Traceable) {
            TraceableContext tempTraceableContext = ((Traceable) response).getTraceableContext();
            if (tempTraceableContext != null) {
                traceableContext = tempTraceableContext;
            }
        }
    }

    // only for constructor
    private void updateCallbackHolderFromResponse(Response response) {
        if (response instanceof Callbackable) {
            Callbackable holder = ((Callbackable) response).getCallbackHolder();
            if (holder != null) {
                callbackHolder = holder;
            }
        }
    }
}
