package com.weibo.api.motan.transport.netty4.admin;

import com.weibo.api.motan.admin.AdminHandler;
import com.weibo.api.motan.admin.AdminServer;
import com.weibo.api.motan.admin.AdminServerFactory;
import com.weibo.api.motan.core.extension.SpiMeta;
import com.weibo.api.motan.exception.MotanFrameworkException;
import com.weibo.api.motan.rpc.URL;

/**
 * @author zhanglei28
 * @date 2023/11/3.
 */
@SpiMeta(name = "netty4")
public class NettyAdminServerFactory implements AdminServerFactory {

    @Override
    public AdminServer createServer(URL url, AdminHandler adminHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
