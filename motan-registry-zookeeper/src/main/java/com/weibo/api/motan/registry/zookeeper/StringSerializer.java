package com.weibo.api.motan.registry.zookeeper;

import com.weibo.api.motan.util.ByteUtil;
import org.I0Itec.zkclient.exception.ZkMarshallingError;
import org.I0Itec.zkclient.serialize.SerializableSerializer;
import java.io.ObjectStreamConstants;
import java.io.UnsupportedEncodingException;

public class StringSerializer extends SerializableSerializer {

    @Override
    public Object deserialize(byte[] bytes) throws ZkMarshallingError {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] serialize(Object obj) throws ZkMarshallingError {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
