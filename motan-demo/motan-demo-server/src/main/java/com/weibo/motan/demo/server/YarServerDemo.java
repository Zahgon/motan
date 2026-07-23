/*
 * Copyright 2009-2016 Weibo, Inc.
 * 
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except
 * in compliance with the License. You may obtain a copy of the License at
 * 
 * http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software distributed under the License
 * is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express
 * or implied. See the License for the specific language governing permissions and limitations under
 * the License.
 */
package com.weibo.motan.demo.server;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.weibo.motan.demo.service.YarService;

public class YarServerDemo implements YarService {

    public String hello(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // local
    public static void main(String[] args) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void testVoid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String testArgVoid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String testString(String arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int testInt(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer testInteger(Integer integer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean testBoolean(boolean b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long testLong(long l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public float testFloat(Float f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double testDouble(Double d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Object> testList(List<Object> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> testMap(Map<String, Object> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
