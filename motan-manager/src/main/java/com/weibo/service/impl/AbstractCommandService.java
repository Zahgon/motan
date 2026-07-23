package com.weibo.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.weibo.api.motan.registry.support.command.RpcCommand;
import com.weibo.api.motan.registry.support.command.RpcCommandUtil;
import com.weibo.api.motan.util.LoggerUtil;
import com.weibo.dao.OperationRecordMapper;
import com.weibo.model.OperationRecord;
import com.weibo.service.CommandService;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.ArrayList;
import java.util.List;

public abstract class AbstractCommandService implements CommandService {

    @Autowired(required = false)
    private OperationRecordMapper recordMapper;

    @Override
    public boolean addCommand(String group, RpcCommand.ClientCommand command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean updateCommand(String group, RpcCommand.ClientCommand command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean deleteCommand(String group, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getRpcCommandMaxIndex(RpcCommand rpcCommand) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<JSONObject> previewCommand(String group, RpcCommand.ClientCommand clientCommand, String previewIP) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RpcCommand buildCommand(String group, RpcCommand.ClientCommand clientCommand) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<OperationRecord> getAllRecord() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
