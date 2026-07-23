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
package com.weibo.api.motan.util;

import com.weibo.api.motan.switcher.LocalSwitcherService;
import com.weibo.api.motan.switcher.Switcher;
import com.weibo.api.motan.switcher.SwitcherListener;
import com.weibo.api.motan.switcher.SwitcherService;

/**
 * 静态开关工具类。一般全局开关使用此类。 可以替换switcherService为不同实现
 *
 * @author zhanglei
 */
public class MotanSwitcherUtil {

    private static SwitcherService switcherService = new LocalSwitcherService();

    public static void initSwitcher(String switcherName, boolean initialValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isOpen(String switcherName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isOpen(Switcher switcher, String switcherName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean switcherIsOpenWithDefault(String switcherName, boolean defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setSwitcherValue(String switcherName, boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SwitcherService getSwitcherService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setSwitcherService(SwitcherService switcherService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void registerSwitcherListener(String switcherName, SwitcherListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean canHoldSwitcher() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Switcher getSwitcher(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static synchronized Switcher getOrInitSwitcher(String name, boolean defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
