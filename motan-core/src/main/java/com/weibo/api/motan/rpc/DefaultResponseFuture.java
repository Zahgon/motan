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
package com.weibo.api.motan.rpc;

import com.weibo.api.motan.common.FutureState;
import com.weibo.api.motan.exception.MotanErrorMsgConstant;
import com.weibo.api.motan.exception.MotanFrameworkException;
import com.weibo.api.motan.exception.MotanServiceException;
import com.weibo.api.motan.protocol.rpc.RpcProtocolVersion;
import com.weibo.api.motan.serialize.DeserializableObject;
import com.weibo.api.motan.util.LoggerUtil;
import com.weibo.api.motan.util.MotanFrameworkUtil;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.Executor;

/**
 * Created by zhanglei28 on 2017/9/11.
 */
public class DefaultResponseFuture implements ResponseFuture, Callbackable, Traceable {

    protected final Object lock = new Object();

    protected volatile FutureState state = FutureState.DOING;

    protected Object result = null;

    protected Exception exception = null;

    protected long createTime = System.currentTimeMillis();

    protected int timeout;

    protected long processTime = 0;

    protected Request request;

    protected List<FutureListener> listeners;

    protected String remoteInfo;

    protected Class<?> returnType;

    // rpc协议版本兼容时可以回传一些额外的信息
    private Map<String, String> attachments;

    private final TraceableContext traceableContext = new TraceableContext();

    private final DefaultCallbackHolder callbackHolder = new DefaultCallbackHolder();

    public DefaultResponseFuture(Request requestObj, int timeout, URL serverUrl) {
        this.request = requestObj;
        this.timeout = timeout;
        this.remoteInfo = serverUrl.getServerPortStr();
    }

    public DefaultResponseFuture(Request requestObj, int timeout, String remoteInfo) {
        this.request = requestObj;
        this.timeout = timeout;
        this.remoteInfo = remoteInfo;
    }

    @Override
    public // for client end
    void onSuccess(Response response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public // for client end
    void onFailure(Response response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public // for server end
    void onSuccess(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public // for server end
    void onFailure(Exception e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Exception getException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean cancel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean cancel(Exception e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isCancelled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isDone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isSuccess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addListener(FutureListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getCreateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setReturnType(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getRequestObj() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FutureState getState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void timeoutSoCancel() {
        this.processTime = System.currentTimeMillis() - createTime;
        synchronized (lock) {
            if (!isDoing()) {
                return;
            }
            state = FutureState.CANCELLED;
            exception = new MotanServiceException(this.getClass().getName() + " request timeout: remote info =" + remoteInfo + " " + MotanFrameworkUtil.toString(request) + " cost=" + (System.currentTimeMillis() - createTime), MotanErrorMsgConstant.SERVICE_TIMEOUT, false);
            lock.notifyAll();
        }
        notifyListeners();
    }

    private void notifyListeners() {
        if (listeners != null) {
            for (FutureListener listener : listeners) {
                notifyListener(listener);
            }
        }
    }

    private void notifyListener(FutureListener listener) {
        try {
            listener.operationComplete(this);
        } catch (Throwable t) {
            LoggerUtil.error(this.getClass().getName() + " notifyListener Error: " + listener.getClass().getSimpleName(), t);
        }
    }

    private boolean isDoing() {
        return state.isDoingState();
    }

    protected boolean done() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getRequestId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Object getValueOrThrowable() {
        if (exception != null) {
            throw (exception instanceof RuntimeException) ? (RuntimeException) exception : new MotanServiceException(exception.getMessage(), exception);
        }
        if (result != null && returnType != null && result instanceof DeserializableObject) {
            try {
                result = ((DeserializableObject) result).deserialize(returnType);
            } catch (IOException e) {
                LoggerUtil.error("deserialize response value fail! return type:" + returnType, e);
                throw new MotanFrameworkException("deserialize return value fail! deserialize type:" + returnType, e);
            }
        }
        return result;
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
    public TraceableContext getTraceableContext() {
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

    @Override
    public void addFinishCallback(Runnable runnable, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onFinish() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Callbackable getCallbackHolder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
