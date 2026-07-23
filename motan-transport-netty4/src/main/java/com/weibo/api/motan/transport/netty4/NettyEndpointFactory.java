package com.weibo.api.motan.transport.netty4;

import com.weibo.api.motan.core.extension.SpiMeta;
import com.weibo.api.motan.rpc.URL;
import com.weibo.api.motan.transport.Client;
import com.weibo.api.motan.transport.MessageHandler;
import com.weibo.api.motan.transport.Server;
import com.weibo.api.motan.transport.support.AbstractEndpointFactory;

/**
 * @author sunnights
 */
@SpiMeta(name = "motan")
public class NettyEndpointFactory extends AbstractEndpointFactory {

    @Override
    protected Server innerCreateServer(URL url, MessageHandler messageHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Client innerCreateClient(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
