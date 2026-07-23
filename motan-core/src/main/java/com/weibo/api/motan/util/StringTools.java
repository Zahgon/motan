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
package com.weibo.api.motan.util;

import com.weibo.api.motan.common.MotanConstants;
import org.apache.commons.lang3.StringUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.*;
import java.util.stream.Collectors;

/**
 * String utils
 *
 * @author fishermen
 * @version V1.0 created at: 2013-5-28
 */
public class StringTools {

    public static int parseInteger(String intStr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String urlEncode(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String urlDecode(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toQueryString(Map<String, String> ps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // 切分string，去重去空
    public static Set<String> splitSet(String str, String regex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String joinNotBlank(String separator, String... strings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
