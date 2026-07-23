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
package com.weibo.api.motan.registry.support.command;

import com.alibaba.fastjson.JSON;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.weibo.api.motan.util.LoggerUtil;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RpcCommandUtil {

    public static RpcCommand stringToCommand(String commandString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String commandToString(RpcCommand command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static PatternEvaluator evaluator = new PatternEvaluator();

    public static boolean match(String expression, String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 匹配规则解析类
     */
    private static class PatternEvaluator {

        Pattern pattern = Pattern.compile("[a-zA-Z0-9_$.*]+");

        Set<Character> all = ImmutableSet.of('(', ')', '0', '1', '!', '&', '|');

        Map<Character, ImmutableSet<Character>> following = ImmutableMap.<Character, ImmutableSet<Character>>builder().put('(', ImmutableSet.of('0', '1', '!')).put(')', ImmutableSet.of('|', '&', ')')).put('0', ImmutableSet.of('|', '&', ')')).put('1', ImmutableSet.of('|', '&', ')')).put('!', ImmutableSet.of('(', '0', '1', '!')).put('&', ImmutableSet.of('(', '0', '1', '!')).put('|', ImmutableSet.of('(', '0', '1', '!')).build();

        boolean match(String expression, String path) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        char evalWithinParentheses(LinkedList<Character> list) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void syntaxError() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void syntaxError(String s) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void support(char c) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void supportFollowing(char prev, char c) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
