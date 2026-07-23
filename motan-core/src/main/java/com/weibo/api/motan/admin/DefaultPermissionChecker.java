package com.weibo.api.motan.admin;

import com.weibo.api.motan.common.MotanConstants;
import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.rpc.Request;
import com.weibo.api.motan.util.MotanGlobalConfigUtil;
import com.weibo.api.motan.util.MotanSwitcherUtil;
import org.apache.commons.lang3.StringUtils;

/**
 * @author zhanglei28
 * @date 2023/11/3.
 */
public class DefaultPermissionChecker implements PermissionChecker {

    public static final String ADMIN_DISABLE_SWITCHER = "feature.motan.admin.disable";

    protected String token;

    public DefaultPermissionChecker() {
        init();
    }

    @Override
    public boolean check(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean extendValidate(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String getToken(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void init() {
        // set token
        String token = System.getenv(MotanConstants.ENV_MOTAN_ADMIN_TOKEN);
        if (StringUtils.isBlank(token)) {
            token = MotanGlobalConfigUtil.getConfig(MotanConstants.ADMIN_TOKEN);
        }
        if (token != null) {
            this.token = token.trim();
        }
        MotanSwitcherUtil.switcherIsOpenWithDefault(ADMIN_DISABLE_SWITCHER, false);
    }
}
