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
package com.weibo.api.motan.protocol.restful.support;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;
import org.apache.commons.lang3.StringUtils;
import org.jboss.resteasy.specimpl.BuiltResponse;
import org.jboss.resteasy.util.Base64;
import com.weibo.api.motan.common.MotanConstants;
import com.weibo.api.motan.util.LoggerUtil;
import com.weibo.api.motan.util.StringTools;

public class RestfulUtil {

    public static final String ATTACHMENT_HEADER = "X-Attach";

    public static final String EXCEPTION_HEADER = "X-Exception";

    public static boolean isRpcRequest(MultivaluedMap<String, String> headers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void encodeAttachments(MultivaluedMap<String, Object> headers, Map<String, String> attachments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, String> decodeAttachments(MultivaluedMap<String, String> headers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Response serializeError(Exception ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Exception getCause(BuiltResponse resp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
