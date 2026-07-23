package com.weibo.api.motan.registry.consul.client;

import com.ecwid.consul.v1.ConsulClient;
import com.ecwid.consul.v1.QueryParams;
import com.ecwid.consul.v1.Response;
import com.ecwid.consul.v1.agent.model.NewService;
import com.ecwid.consul.v1.health.model.HealthService;
import com.ecwid.consul.v1.health.model.HealthService.Service;
import com.ecwid.consul.v1.kv.model.GetValue;
import com.weibo.api.motan.registry.consul.ConsulConstants;
import com.weibo.api.motan.registry.consul.ConsulResponse;
import com.weibo.api.motan.registry.consul.ConsulService;
import com.weibo.api.motan.registry.consul.ConsulUtils;
import com.weibo.api.motan.util.LoggerUtil;
import java.util.ArrayList;
import java.util.List;

public class ConsulEcwidClient extends MotanConsulClient {

    protected ConsulClient client;

    public ConsulEcwidClient(String host, int port) {
        super(host, port);
        client = new ConsulClient(host, port);
        LoggerUtil.info("ConsulEcwidClient init finish. client host:" + host + ", port:" + port);
    }

    @Override
    public void checkPass(String serviceid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void registerService(ConsulService service) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void unregisterService(String serviceid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConsulResponse<List<ConsulService>> lookupHealthService(String serviceName, long lastConsulIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String lookupCommand(String group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private NewService convertService(ConsulService service) {
        NewService newService = new NewService();
        newService.setAddress(service.getAddress());
        newService.setId(service.getId());
        newService.setName(service.getName());
        newService.setPort(service.getPort());
        newService.setTags(service.getTags());
        NewService.Check check = new NewService.Check();
        check.setTtl(service.getTtl() + "s");
        newService.setCheck(check);
        return newService;
    }

    private ConsulService convertToConsulService(HealthService healthService) {
        ConsulService service = new ConsulService();
        Service org = healthService.getService();
        service.setAddress(org.getAddress());
        service.setId(org.getId());
        service.setName(org.getService());
        service.setPort(org.getPort());
        service.setTags(org.getTags());
        return service;
    }

    @Override
    public void checkFail(String serviceid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
