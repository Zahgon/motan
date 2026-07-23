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
package com.weibo.motan.benchmark;

import com.alibaba.fastjson.JSON;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class Person implements Serializable {

    private String name;

    private FullName fullName;

    private Date birthday;

    private List<String> phoneNumber;

    private List<String> email;

    private Map<String, String> address;

    private List<Person> friends;

    public Person() {
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FullName getFullName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFullName(FullName fullName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getBirthday() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBirthday(Date birthday) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getPhoneNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPhoneNumber(List<String> phoneNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getEmail() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEmail(List<String> email) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAddress(Map<String, String> address) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Person> getFriends() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFriends(List<Person> friends) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
