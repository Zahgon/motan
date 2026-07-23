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
package com.weibo.api.motan.switcher;

/**
 * @author maijunsheng
 * @version 创建时间：2013-6-14
 */
public class Switcher {

    private volatile boolean value;

    // 开关名
    private String name;

    public Switcher(String name, boolean value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void onSwitcher() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void offSwitcher() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValue(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
