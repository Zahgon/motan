package com.weibo.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.ecwid.consul.v1.ConsulClient;
import com.ecwid.consul.v1.Response;
import com.ecwid.consul.v1.kv.model.GetValue;
import com.weibo.api.motan.registry.consul.ConsulConstants;
import com.weibo.api.motan.registry.support.command.RpcCommand;
import com.weibo.api.motan.registry.support.command.RpcCommandUtil;
import com.weibo.api.motan.util.LoggerUtil;
import com.weibo.utils.ConsulClientWrapper;
import org.apache.commons.codec.binary.Base64;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;

@Service
@Lazy
public class ConsulCommandService extends AbstractCommandService {

    @Autowired
    private ConsulClientWrapper clientWrapper;

    private ConsulClient consulClient;

    @PostConstruct
    void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<JSONObject> getAllCommands() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getCommands(String groupName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean setCommand(String group, RpcCommand command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 去除group的datacenter前缀
     *
     * @param group
     * @return
     */
    private String removeDatacenterPrefix(String group) {
        int index = group.indexOf(":");
        if (index > 0) {
            return group.substring(group.indexOf(":") + 1);
        } else {
            return group;
        }
    }

    /**
     * 去除group的motan标识前缀
     *
     * @param group
     * @return
     */
    private String removeGroupNamePrefix(String group) {
        if (group.contains(ConsulConstants.CONSUL_SERVICE_MOTAN_PRE)) {
            return removeDatacenterPrefix(group).substring(ConsulConstants.CONSUL_SERVICE_MOTAN_PRE.length());
        } else {
            return group;
        }
    }
}
