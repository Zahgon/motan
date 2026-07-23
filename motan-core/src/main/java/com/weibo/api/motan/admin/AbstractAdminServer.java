package com.weibo.api.motan.admin;

import com.weibo.api.motan.exception.MotanFrameworkException;
import com.weibo.api.motan.rpc.DefaultRequest;
import com.weibo.api.motan.rpc.Request;
import com.weibo.api.motan.rpc.Response;
import com.weibo.api.motan.rpc.URL;
import com.weibo.api.motan.serialize.DeserializableObject;
import com.weibo.api.motan.transport.Channel;
import com.weibo.api.motan.transport.MessageHandler;
import java.io.IOException;
import java.util.Map;

/**
 * @author zhanglei28
 * @date 2023/11/3.
 */
public abstract class AbstractAdminServer implements AdminServer {

    protected URL url;

    protected AdminHandler adminHandler;

    @Override
    public URL getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AdminHandler getAdminHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // adapt to Motan RPC server
    public static class RpcServerHandler implements MessageHandler {

        private final Class<?>[] paramClass = new Class[] { Map.class };

        private final AdminHandler adminHandler;

        public RpcServerHandler(AdminHandler adminHandler) {
            this.adminHandler = adminHandler;
        }

        @Override
        public Object handle(Channel channel, Object message) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected void processLazyDeserialize(Request request) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
