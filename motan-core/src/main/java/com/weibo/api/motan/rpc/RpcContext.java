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

import com.weibo.api.motan.common.URLParamType;
import java.util.HashMap;
import java.util.Map;

/**
 * rpc session context
 *
 * @author maijunsheng
 */
public class RpcContext {

    private static final ThreadLocal<RpcContext> LOCAL_CONTEXT = new ThreadLocal<RpcContext>() {

        @Override
        protected RpcContext initialValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    private Map<Object, Object> attributes = new HashMap<Object, Object>();

    // attachment in rpc context. not same with request's attachments
    private Map<String, String> attachments = new HashMap<String, String>();

    private Request request;

    private Response response;

    private String clientRequestId = null;

    public static RpcContext getContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RpcContext init(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RpcContext init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void destroy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRequestId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putAttribute(Object key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getAttribute(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeAttribute(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<Object, Object> getAttributes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRpcAttachment(String key, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRpcAttachment(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeRpcAttachment(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getRpcAttachments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Request getRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRequest(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Response getResponse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResponse(Response response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getClientRequestId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setClientRequestId(String clientRequestId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
