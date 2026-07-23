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
import com.weibo.service.RegistryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;
import java.util.List;

/**
 * Created by Zhang Yu on 2015/11/2 0002.
 */
@RestController
@RequestMapping(value = "/api")
public class ServerController {

    @Resource(name = "${registry.type}" + "RegistryService")
    private RegistryService registryService;

    @RequestMapping(value = "/groups", method = RequestMethod.GET)
    public ResponseEntity<List<String>> getAllGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(value = "/{group}/services", method = RequestMethod.GET)
    public ResponseEntity<List<String>> getServicesByGroup(@PathVariable("group") String group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(value = "/{group}/{service}/{nodeType}/nodes", method = RequestMethod.GET)
    public ResponseEntity<List<JSONObject>> getServiceNodes(@PathVariable("group") String group, @PathVariable("service") String service, @PathVariable("nodeType") String nodeType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(value = "/{group}/nodes", method = RequestMethod.GET)
    public ResponseEntity<List<JSONObject>> getAllNodes(@PathVariable("group") String group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
