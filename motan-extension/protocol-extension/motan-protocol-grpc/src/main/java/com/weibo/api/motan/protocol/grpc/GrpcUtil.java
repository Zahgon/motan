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
package com.weibo.api.motan.protocol.grpc;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.util.JsonFormat;
import com.weibo.api.motan.exception.MotanFrameworkException;
import com.weibo.api.motan.protocol.grpc.annotation.GrpcConfig;
import io.grpc.MethodDescriptor;
import io.grpc.ServerServiceDefinition;
import io.grpc.ServiceDescriptor;
import io.grpc.Status;
import org.apache.commons.lang3.StringUtils;
import java.io.*;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.HashMap;

/**
 * @Description TODO
 * @author zhanglei
 * @date Oct 13, 2016
 */
public class GrpcUtil {

    @SuppressWarnings("rawtypes")
    private static HashMap<String, HashMap<String, MethodDescriptor>> serviceMap = new HashMap<String, HashMap<String, MethodDescriptor>>();

    public static final String JSON_CODEC = "grpc-pb-json";

    @SuppressWarnings({ "unchecked", "rawtypes" })
    public static ServerServiceDefinition getServiceDefByAnnotation(Class<?> clazz) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String getGrpcClassName(Class<?> clazz) {
        GrpcConfig config = clazz.getAnnotation(GrpcConfig.class);
        if (config == null || StringUtils.isBlank(config.grpc())) {
            throw new MotanFrameworkException("can not find grpc config in class " + clazz.getName());
        }
        return config.grpc();
    }

    public static ServiceDescriptor getServiceDesc(String clazzName) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    public static HashMap<String, MethodDescriptor> getMethodDescriptorByAnnotation(Class<?> clazz, String serialization) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Method getMethod(String name, Class<?> interfaceClazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MethodDescriptor convertJsonDescriptor(MethodDescriptor oldDesc, Class req, Class res) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MethodDescriptor.Marshaller getJsonMarshaller(Class clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends Message> MethodDescriptor.Marshaller<T> jsonMarshaller(final T defaultInstance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
