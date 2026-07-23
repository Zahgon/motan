/*
 *  Copyright 2009-2016 Weibo, Inc.
 *
 *    Licensed under the Apache License, Version 2.0 (the "License");
 *    you may not use this file except in compliance with the License.
 *    You may obtain a copy of the License at
 *
 *        http://www.apache.org/licenses/LICENSE-2.0
 *
 *    Unless required by applicable law or agreed to in writing, software
 *    distributed under the License is distributed on an "AS IS" BASIS,
 *    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *    See the License for the specific language governing permissions and
 *    limitations under the License.
 */
package com.weibo.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.weibo.api.motan.common.MotanConstants;
import com.weibo.api.motan.registry.support.command.RpcCommand;
import com.weibo.api.motan.registry.support.command.RpcCommandUtil;
import com.weibo.utils.ZkClientWrapper;
import org.I0Itec.zkclient.ZkClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;

@Service
@Lazy
public class ZookeeperCommandService extends AbstractCommandService {

    @Autowired
    private ZkClientWrapper clientWrapper;

    private ZkClient zkClient;

    @PostConstruct
    void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<JSONObject> getAllCommands() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<String> getChildren(String path) {
        List<String> children = new ArrayList<String>();
        if (zkClient.exists(path)) {
            children = zkClient.getChildren(path);
        }
        return children;
    }

    @Override
    public String getCommands(String groupName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getCommandPath(String groupName) {
        return MotanConstants.ZOOKEEPER_REGISTRY_NAMESPACE + MotanConstants.PATH_SEPARATOR + groupName + MotanConstants.ZOOKEEPER_REGISTRY_COMMAND;
    }

    @Override
    public boolean setCommand(String group, RpcCommand command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
