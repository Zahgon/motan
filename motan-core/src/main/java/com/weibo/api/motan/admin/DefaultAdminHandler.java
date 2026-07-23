package com.weibo.api.motan.admin;

import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.exception.MotanAbstractException;
import com.weibo.api.motan.exception.MotanFrameworkException;
import com.weibo.api.motan.rpc.Request;
import com.weibo.api.motan.rpc.Response;
import com.weibo.api.motan.util.LoggerUtil;
import org.apache.commons.lang3.StringUtils;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author zhanglei28
 * @date 2023/11/3.
 */
public class DefaultAdminHandler implements AdminHandler {

    protected PermissionChecker permissionChecker;

    protected ConcurrentHashMap<String, AdminCommandHandler> routeHandlers = new ConcurrentHashMap<>();

    public DefaultAdminHandler() {
        this(AdminUtil.getDefaultPermissionChecker());
    }

    public DefaultAdminHandler(PermissionChecker permissionChecker) {
        if (permissionChecker == null) {
            throw new MotanFrameworkException("permissionChecker can not be null");
        }
        this.permissionChecker = permissionChecker;
    }

    @Override
    public Response handle(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addCommandHandler(AdminCommandHandler adminCommandHandler, boolean override) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PermissionChecker updatePermissionChecker(PermissionChecker permissionChecker) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getCommandSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
