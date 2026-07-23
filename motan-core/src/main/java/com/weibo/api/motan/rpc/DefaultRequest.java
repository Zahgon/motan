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

import com.weibo.api.motan.protocol.rpc.RpcProtocolVersion;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Rpc Request
 *
 * @author fishermen
 * @version V1.0 created at: 2013-5-16
 */
public class DefaultRequest implements Request, Traceable, Serializable {

    private static final long serialVersionUID = 1168814620391610215L;

    private String interfaceName;

    private String methodName;

    private String paramtersDesc;

    private Object[] arguments;

    private Map<String, String> attachments;

    private int retries = 0;

    private long requestId;

    private byte rpcProtocolVersion = RpcProtocolVersion.VERSION_1.getVersion();

    // default serialization is hession2
    private int serializeNumber = 0;

    private TraceableContext traceableContext = new TraceableContext();

    @Override
    public String getInterfaceName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInterfaceName(String interfaceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getMethodName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMethodName(String methodName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getParamtersDesc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setParamtersDesc(String paramtersDesc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object[] getArguments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setArguments(Object[] arguments) {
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
    public long getRequestId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRequestId(long requestId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getRetries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setRetries(int retries) {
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

    public TraceableContext getTraceableContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
