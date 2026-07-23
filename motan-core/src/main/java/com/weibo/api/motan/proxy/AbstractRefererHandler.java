package com.weibo.api.motan.proxy;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;
import com.weibo.api.motan.common.MotanConstants;
import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.exception.MotanErrorMsgConstant;
import com.weibo.api.motan.exception.MotanFrameworkException;
import com.weibo.api.motan.exception.MotanServiceException;
import com.weibo.api.motan.rpc.Caller;
import com.weibo.api.motan.rpc.DefaultRequest;
import com.weibo.api.motan.rpc.DefaultResponseFuture;
import com.weibo.api.motan.rpc.Request;
import com.weibo.api.motan.rpc.Response;
import com.weibo.api.motan.rpc.ResponseFuture;
import com.weibo.api.motan.rpc.RpcContext;
import com.weibo.api.motan.rpc.URL;
import com.weibo.api.motan.serialize.DeserializableObject;
import com.weibo.api.motan.switcher.Switcher;
import com.weibo.api.motan.switcher.SwitcherService;
import com.weibo.api.motan.util.ExceptionUtil;
import com.weibo.api.motan.util.LoggerUtil;
import com.weibo.api.motan.util.MotanFrameworkUtil;
import com.weibo.api.motan.util.MotanSwitcherUtil;
import com.weibo.api.motan.util.ReflectUtil;
import com.weibo.api.motan.util.RequestIdGenerator;

/**
 * @author sunnights
 */
public class AbstractRefererHandler<T> {

    protected List<Caller<T>> callers;

    protected Class<T> clz;

    protected SwitcherService switcherService = null;

    protected String interfaceName;

    protected URL url;

    protected boolean isSingleCluster = false;

    void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Object invokeRequest(Request request, Class<?> returnType, boolean async) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Object call(Caller<T> caller, URL refUrl, Request request, Class<?> returnType, boolean async) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean isLocalMethod(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean fillDefaultRequest(DefaultRequest request, Method method, Object[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Class<?> getRealReturnType(boolean asyncCall, Class<?> clazz, Method method, String methodName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void fillWithContext(Request request, boolean async) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Object getDefaultReturnValue(Class<?> returnType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class PrimitiveDefault {

        private static boolean defaultBoolean;

        private static char defaultChar;

        private static byte defaultByte;

        private static short defaultShort;

        private static int defaultInt;

        private static long defaultLong;

        private static float defaultFloat;

        private static double defaultDouble;

        private static final Map<Class<?>, Object> primitiveValues = new HashMap<>();

        static {
            primitiveValues.put(boolean.class, defaultBoolean);
            primitiveValues.put(char.class, defaultChar);
            primitiveValues.put(byte.class, defaultByte);
            primitiveValues.put(short.class, defaultShort);
            primitiveValues.put(int.class, defaultInt);
            primitiveValues.put(long.class, defaultLong);
            primitiveValues.put(float.class, defaultFloat);
            primitiveValues.put(double.class, defaultDouble);
        }

        public static Object getDefaultReturnValue(Class<?> returnType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
