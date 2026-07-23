package com.weibo.api.motan.transport.netty4.http;

import io.netty.buffer.Unpooled;
import io.netty.handler.codec.http.*;
import io.netty.handler.codec.http.multipart.Attribute;
import io.netty.handler.codec.http.multipart.HttpPostRequestDecoder;
import io.netty.handler.codec.http.multipart.InterfaceHttpData;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * @author zhanglei28
 * @date 2023/11/22.
 */
public class NettyHttpUtil {

    public static String addQueryParams(String uri, Map<String, String> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void addPostParams(HttpRequest request, Map<String, String> params) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FullHttpResponse buildResponse(String msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FullHttpResponse buildErrorResponse(String errMsg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FullHttpResponse buildDefaultResponse(String msg, HttpResponseStatus status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
