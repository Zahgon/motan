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
package com.weibo.api.motan.protocol.v2motan;

import com.weibo.api.motan.exception.MotanServiceException;
import java.nio.ByteBuffer;

/**
 * Created by zhanglei28 on 2017/6/27.
 */
public class GrowableByteBuffer {

    public static int encodeZigZag32(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long encodeZigZag64(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int decodeZigZag32(int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long decodeZigZag64(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ByteBuffer buf;

    public GrowableByteBuffer(int initSize) {
        this.buf = ByteBuffer.allocate(initSize);
    }

    public GrowableByteBuffer(ByteBuffer buf) {
        this.buf = buf;
    }

    public void put(byte b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void put(int index, byte b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void put(byte[] b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putShort(short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putShort(int index, short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putInt(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putInt(int index, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putLong(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putLong(int index, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putFloat(float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putFloat(int index, float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putDouble(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putDouble(int index, double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int putZigzag32(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int putZigzag64(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int putVarint(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte get(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void get(byte[] dst) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public short getShort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public short getShort(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getInt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getInt(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getLong(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public float getFloat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public float getFloat(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getDouble() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getDouble(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getZigZag32() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getZigZag64() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getVarint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void flip() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int position() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void position(int newPosition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int limit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void limit(int newLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int capacity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int remaining() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ByteBuffer grow(int size) {
        ByteBuffer newbuf = ByteBuffer.allocate(size);
        newbuf.put(buf.array());
        newbuf.position(buf.position());
        return newbuf;
    }

    private void ensureBufferEnough(int need) {
        int expandSize = buf.position() + need;
        if (buf.capacity() < expandSize) {
            int size = buf.capacity() * 2;
            while (size < expandSize) {
                size = size * 2;
            }
            buf = grow(size);
        }
    }
}
