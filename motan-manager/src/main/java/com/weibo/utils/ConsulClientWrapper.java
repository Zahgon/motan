package com.weibo.utils;

import com.ecwid.consul.v1.ConsulClient;
import com.weibo.api.motan.exception.MotanFrameworkException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

@Component
@Lazy
@Scope("singleton")
public class ConsulClientWrapper {

    @Value("${registry.url}")
    private String registryUrl;

    private ConsulClient consulClient;

    @PostConstruct
    void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @PreDestroy
    void destory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConsulClient getConsulClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
