package com.weibo.api.motan.admin;

import com.alibaba.fastjson.JSONObject;
import com.weibo.api.motan.exception.MotanServiceException;
import com.weibo.api.motan.rpc.DefaultResponse;
import com.weibo.api.motan.rpc.Request;
import java.util.Collections;
import java.util.Map;

/**
 * @author zhanglei28
 * @date 2023/11/3.
 */
public class AdminUtil {

    private static final DefaultPermissionChecker DEFAULT_PERMISSION_CHECKER = new DefaultPermissionChecker();

    private static final AdminHandler DEFAULT_ADMIN_HANDLER = new DefaultAdminHandler();

    public static AdminHandler getDefaultAdminHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PermissionChecker getDefaultPermissionChecker() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void addCommandHandler(AdminCommandHandler adminCommandHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void addCommandHandler(AdminCommandHandler adminCommandHandler, boolean override) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void updatePermissionChecker(PermissionChecker permissionChecker) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DefaultResponse buildResponse(Request request, String returnValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DefaultResponse buildErrorResponse(Request request, String errMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toJsonErrorMessage(String errMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DefaultResponse unknownCommand(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DefaultResponse notAllowed(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static Map<String, String> getParams(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
