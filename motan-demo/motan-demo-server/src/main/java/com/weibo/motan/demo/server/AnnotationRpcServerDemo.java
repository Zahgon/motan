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
package com.weibo.motan.demo.server;

import com.weibo.api.motan.common.MotanConstants;
import com.weibo.api.motan.config.springsupport.BasicServiceConfigBean;
import com.weibo.api.motan.config.springsupport.ProtocolConfigBean;
import com.weibo.api.motan.config.springsupport.RegistryConfigBean;
import com.weibo.api.motan.util.MotanSwitcherUtil;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@Configuration
@ComponentScan
public class AnnotationRpcServerDemo {

    public static void main(String[] args) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Bean(name = "demoMotan")
    public ProtocolConfigBean protocolConfig1() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Bean(name = "motan")
    public ProtocolConfigBean protocolConfig2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Bean(name = "registryConfig1")
    public RegistryConfigBean registryConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Bean(name = "proxy_reg")
    public RegistryConfigBean registryProxyConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Bean
    public BasicServiceConfigBean baseServiceConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
