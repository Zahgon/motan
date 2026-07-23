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
package com.weibo.api.motan.config.springsupport;

import com.weibo.api.motan.config.BasicRefererInterfaceConfig;
import com.weibo.api.motan.config.ProtocolConfig;
import com.weibo.api.motan.config.RegistryConfig;
import com.weibo.api.motan.config.springsupport.util.SpringBeanUtil;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.InitializingBean;
import java.util.Collections;
import java.util.List;

/**
 * @author fld
 *         <p>
 *         Created by fld on 16/5/13.
 */
public class BasicRefererConfigBean extends BasicRefererInterfaceConfig implements BeanNameAware, InitializingBean, BeanFactoryAware {

    private String protocolNames;

    private String registryNames;

    private BeanFactory beanFactory;

    @Override
    public void setBeanName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProtocol(String protocolNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRegistry(String registryNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ProtocolConfig> extractProtocols(String protocols, BeanFactory beanFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<RegistryConfig> extractRegistries(String registries, BeanFactory beanFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCheck(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAccessLog(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
