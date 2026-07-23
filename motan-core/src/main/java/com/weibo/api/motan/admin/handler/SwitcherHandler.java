/*
 *
 *   Copyright 2009-2024 Weibo, Inc.
 *
 *     Licensed under the Apache License, Version 2.0 (the "License");
 *     you may not use this file except in compliance with the License.
 *     You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 *     Unless required by applicable law or agreed to in writing, software
 *     distributed under the License is distributed on an "AS IS" BASIS,
 *     WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *     See the License for the specific language governing permissions and
 *     limitations under the License.
 *
 */
package com.weibo.api.motan.admin.handler;

import com.alibaba.fastjson.JSONObject;
import com.weibo.api.motan.admin.AbstractAdminCommandHandler;
import com.weibo.api.motan.exception.MotanServiceException;
import com.weibo.api.motan.switcher.Switcher;
import com.weibo.api.motan.util.MotanSwitcherUtil;
import org.apache.commons.lang3.StringUtils;
import java.util.List;
import java.util.Map;

/**
 * @author zhanglei28
 */
public class SwitcherHandler extends AbstractAdminCommandHandler {

    private static final String[] commands = new String[] { "/switcher/set", "/switcher/get", "/switcher/getAll" };

    @Override
    protected void process(String command, Map<String, String> params, Map<String, String> attachments, JSONObject result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String[] getCommandName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
