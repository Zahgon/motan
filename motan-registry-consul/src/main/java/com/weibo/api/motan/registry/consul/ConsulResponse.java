package com.weibo.api.motan.registry.consul;

public class ConsulResponse<T> {

    /**
     * consul返回的具体结果
     */
    private T value;

    private Long consulIndex;

    private Boolean consulKnownLeader;

    private Long consulLastContact;

    public T getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValue(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getConsulIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConsulIndex(Long consulIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getConsulKnownLeader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConsulKnownLeader(Boolean consulKnownLeader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getConsulLastContact() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConsulLastContact(Long consulLastContact) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
