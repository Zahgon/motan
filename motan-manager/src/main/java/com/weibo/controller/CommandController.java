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
package com.weibo.controller;

import com.alibaba.fastjson.JSONObject;
import com.weibo.api.motan.registry.support.command.RpcCommand.ClientCommand;
import com.weibo.model.OperationRecord;
import com.weibo.service.CommandService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.List;

/**
 * Created by Zhang Yu on 2015/12/24 0024 18:50.
 */
@RestController
@RequestMapping(value = "/api/commands")
public class CommandController {

    @Resource(name = "${registry.type}" + "CommandService")
    private CommandService commandService;

    @RequestMapping(value = "", method = RequestMethod.GET)
    public ResponseEntity<List<JSONObject>> getAllCommands() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(value = "/{group}", method = RequestMethod.GET)
    public ResponseEntity<String> getCommandsByGroup(@PathVariable("group") String group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(value = "/{group}", method = RequestMethod.POST)
    public ResponseEntity<Boolean> addCommand(@PathVariable("group") String group, @RequestBody ClientCommand clientCommand) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(value = "/{group}", method = RequestMethod.PUT)
    public ResponseEntity<Boolean> updateCommand(@PathVariable("group") String group, @RequestBody ClientCommand clientCommand) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(value = "/{group}/{index}", method = RequestMethod.DELETE)
    public ResponseEntity<Boolean> deleteCommand(@PathVariable("group") String group, @PathVariable("index") int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(value = "/{group}/preview", method = RequestMethod.POST)
    public ResponseEntity<List<JSONObject>> previewCommand(@PathVariable("group") String group, @RequestBody ClientCommand clientCommand, @RequestParam(value = "previewIP", required = false) String previewIP) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(value = "/operationRecord", method = RequestMethod.GET)
    public ResponseEntity<List<OperationRecord>> getAllRecord() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
