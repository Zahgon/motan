/*
 *
 *   Copyright 2009-2016 Weibo, Inc.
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
package com.weibo.motan.demo.client;

import com.weibo.api.motan.config.ProtocolConfig;
import com.weibo.api.motan.config.RefererConfig;
import com.weibo.api.motan.config.RegistryConfig;
import com.weibo.api.motan.proxy.CommonClient;
import com.weibo.api.motan.rpc.Request;
import com.weibo.api.motan.rpc.ResponseFuture;
import com.weibo.breeze.message.GenericMessage;
import com.weibo.breeze.serializer.CommonSerializer;
import com.weibo.motan.demo.service.MotanDemoService;
import com.weibo.motan.demo.service.PbParamService;
import com.weibo.motan.demo.service.model.User;
import io.grpc.examples.routeguide.Point;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Motan2RpcClient {

    public static void main(String[] args) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void print(MotanDemoService service) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void motan2XmlCommonClientDemo(CommonClient client) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void motan2ApiCommonClientDemo() throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void breezeGenericCall(CommonClient client) throws Throwable {
        GenericMessage genericMessage = new GenericMessage("com.weibo.motan.demo.service.model.User");
        genericMessage.putFields(CommonSerializer.getHash("id"), 1);
        genericMessage.putFields(CommonSerializer.getHash("name"), "AAA");
        User user = (User) client.call("rename", new Object[] { genericMessage, "BBB" }, User.class);
        System.out.println(user);
    }
}
