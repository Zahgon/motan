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
package com.weibo.api.motan.codec;

import com.weibo.api.motan.core.extension.ExtensionLoader;
import com.weibo.api.motan.exception.MotanErrorMsgConstant;
import com.weibo.api.motan.exception.MotanFrameworkException;
import com.weibo.api.motan.exception.MotanServiceException;
import com.weibo.api.motan.util.LoggerUtil;
import org.apache.commons.lang3.StringUtils;
import java.io.*;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author maijunsheng
 * @version 创建时间：2013-5-24
 */
public abstract class AbstractCodec implements Codec {

    protected static ConcurrentHashMap<Integer, String> serializations;

    protected void serialize(ObjectOutput output, Object message, Serialization serialize) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Object deserialize(byte[] value, Class<?> type, Serialization serialize) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectOutput createOutput(OutputStream outputStream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectInput createInput(InputStream in) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static synchronized void initAllSerialization() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Serialization getSerializationByNum(int serializationNum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class SafeObjectInputStream extends ObjectInputStream {

        public SafeObjectInputStream(InputStream in) throws IOException {
            super(in);
        }

        @Override
        protected Class<?> resolveClass(ObjectStreamClass desc) throws IOException, ClassNotFoundException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Class<?> resolveProxyClass(String[] interfaces) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
