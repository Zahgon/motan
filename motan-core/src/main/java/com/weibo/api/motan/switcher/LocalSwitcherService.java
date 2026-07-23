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

import com.weibo.api.motan.core.extension.SpiMeta;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * @author maijunsheng
 * @version 创建时间：2013-6-14
 */
@SpiMeta(name = "localSwitcherService")
public class LocalSwitcherService implements SwitcherService {

    private static ConcurrentMap<String, Switcher> switchers = new ConcurrentHashMap<>();

    private ConcurrentHashMap<String, List<SwitcherListener>> listenerMap = new ConcurrentHashMap<>();

    public static Switcher getSwitcherStatic(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Switcher getSwitcher(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Switcher> getAllSwitchers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void initSwitcher(String switcherName, boolean initialValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isOpen(String switcherName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isOpen(String switcherName, boolean defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setValue(String switcherName, boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("all")
    public void registerListener(String switcherName, SwitcherListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void unRegisterListener(String switcherName, SwitcherListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean canHoldSwitcher() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
