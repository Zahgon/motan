package com.weibo.api.motan.config.springsupport.util;

import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.config.RegistryConfig;
import com.weibo.api.motan.util.LoggerUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.BeanFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author fld
 *         Created by fld on 16/7/18.
 */
public class SpringBeanUtil {

    public static final String COMMA_SPLIT_PATTERN = "\\s*[,]+\\s*";

    public static <T> List<T> getMultiBeans(BeanFactory beanFactory, String names, String pattern, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void addRegistryParamBean(RegistryConfig registryConfig, BeanFactory beanFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
