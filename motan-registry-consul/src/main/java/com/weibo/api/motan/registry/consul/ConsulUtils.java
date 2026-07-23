package com.weibo.api.motan.registry.consul;

import com.weibo.api.motan.common.MotanConstants;
import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.rpc.URL;
import com.weibo.api.motan.util.StringTools;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ConsulUtils {

    public static boolean isSame(List<URL> urls1, List<URL> urls2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ConsulService buildService(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static URL buildUrl(ConsulService service) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getUrlClusterInfo(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String convertGroupToServiceName(String group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getGroupFromServiceName(String group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String convertConsulSerivceId(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getPathFromServiceId(String serviceId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getProtocolFromTag(String tag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String convertServiceId(String host, int port, String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
