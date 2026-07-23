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
package com.weibo.api.motan.filter.opentracing;

import io.opentracing.NoopTracer;
import io.opentracing.Span;
import io.opentracing.SpanContext;
import io.opentracing.Tracer;
import io.opentracing.Tracer.SpanBuilder;
import io.opentracing.propagation.Format;
import io.opentracing.propagation.TextMap;
import io.opentracing.propagation.TextMapExtractAdapter;
import java.util.Iterator;
import java.util.Map.Entry;
import com.weibo.api.motan.core.extension.Activation;
import com.weibo.api.motan.core.extension.SpiMeta;
import com.weibo.api.motan.filter.Filter;
import com.weibo.api.motan.rpc.Caller;
import com.weibo.api.motan.rpc.Provider;
import com.weibo.api.motan.rpc.Request;
import com.weibo.api.motan.rpc.Response;
import com.weibo.api.motan.util.LoggerUtil;
import com.weibo.api.motan.util.MotanFrameworkUtil;

/**
 * @Description This filter enables distributed tracing in Motan clients and servers via @see <a
 *              href="http://opentracing.io">The OpenTracing Project </a> : a set of consistent,
 *              expressive, vendor-neutral APIs for distributed tracing and context propagation.
 * @author zhanglei
 * @date Dec 8, 2016
 */
@SpiMeta(name = "opentracing")
@Activation(sequence = 30)
public class OpenTracingFilter implements Filter {

    @Override
    public Response filter(Caller<?> caller, Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Tracer getTracer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Response processRefererTrace(Tracer tracer, Caller<?> caller, Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Response process(Caller<?> caller, Request request, Span span) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String buildOperationName(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void attachTraceInfo(Tracer tracer, Span span, final Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Response processProviderTrace(Tracer tracer, Caller<?> caller, Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Span extractTraceInfo(Request request, Tracer tracer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
