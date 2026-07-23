package com.weibo.utils;

import com.weibo.api.motan.exception.MotanFrameworkException;
import com.weibo.api.motan.registry.zookeeper.StringSerializer;
import org.I0Itec.zkclient.ZkClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

@Component
@Lazy
@Scope("singleton")
public class ZkClientWrapper {

    @Value("${registry.url}")
    private String registryUrl;

    private ZkClient zkClient;

    @PostConstruct
    void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @PreDestroy
    void destory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZkClient getZkClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
