package com.weibo.api.motan.rpc;

import com.alibaba.fastjson.JSON;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * @author sunnights
 */
public class TraceableContext {

    protected AtomicLong receiveTime = new AtomicLong();

    protected AtomicLong sendTime = new AtomicLong();

    protected Map<String, String> traceInfoMap = new ConcurrentHashMap<>();

    public long getReceiveTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setReceiveTime(long receiveTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getSendTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSendTime(long sendTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addTraceInfo(String key, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTraceInfo(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getTraceInfoMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
