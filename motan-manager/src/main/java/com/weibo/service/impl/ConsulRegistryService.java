package com.weibo.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.ecwid.consul.v1.ConsulClient;
import com.ecwid.consul.v1.QueryParams;
import com.ecwid.consul.v1.catalog.model.CatalogService;
import com.ecwid.consul.v1.health.model.Check;
import com.weibo.service.RegistryService;
import com.weibo.utils.ConsulClientWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import javax.annotation.PostConstruct;
import java.util.*;

@Service
@Lazy
public class ConsulRegistryService implements RegistryService {

    @Autowired
    private ConsulClientWrapper clientWrapper;

    private ConsulClient consulClient;

    public ConsulRegistryService() {
    }

    /**
     * Unit Test中使用
     *
     * @param consulClient
     */
    public ConsulRegistryService(ConsulClient consulClient) {
        this.consulClient = consulClient;
    }

    @PostConstruct
    public void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getDatacenters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getServicesByGroup(String dcGroup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<CatalogService> getCatalogServicesByGroup(String dcGroup) {
        QueryParams queryParams = new QueryParams(getDcName(dcGroup));
        return consulClient.getCatalogService(getGroupName(dcGroup), queryParams).getValue();
    }

    @Override
    public List<JSONObject> getNodes(String dcGroup, String service, String nodeType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<JSONObject> getAllNodes(String dcGroup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String formatGroupName(String dc, String groupName) {
        return dc + ":" + groupName;
    }

    private String formatServiceName(CatalogService catalogService) {
        return catalogService.getServiceId().split("-")[1];
    }

    private String getDcName(String dcString) {
        return dcString.substring(0, dcString.indexOf(":"));
    }

    private String getGroupName(String dcGroup) {
        return dcGroup.substring(dcGroup.indexOf(":") + 1);
    }
}
