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
package com.weibo.api.motan.protocol.restful.support;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.jboss.resteasy.client.jaxrs.ResteasyClient;
import org.jboss.resteasy.client.jaxrs.ResteasyClientBuilder;
import org.jboss.resteasy.client.jaxrs.ResteasyWebTarget;
import com.weibo.api.motan.protocol.restful.EndpointFactory;
import com.weibo.api.motan.protocol.restful.RestServer;
import com.weibo.api.motan.rpc.URL;
import com.weibo.api.motan.util.LoggerUtil;
import com.weibo.api.motan.util.MotanFrameworkUtil;

public abstract class AbstractEndpointFactory implements EndpointFactory {

    /**
     * 维持share channel 的service列表 *
     */
    protected final Map<String, RestServer> ipPort2ServerShareChannel = new HashMap<String, RestServer>();

    // 维持share channel 的client列表 <ip:port,client>
    protected final Map<String, ResteasyWebTarget> ipPort2ClientShareChannel = new HashMap<String, ResteasyWebTarget>();

    protected Map<RestServer, Set<String>> server2UrlsShareChannel = new HashMap<RestServer, Set<String>>();

    protected Map<ResteasyWebTarget, Set<String>> client2UrlsShareChannel = new HashMap<ResteasyWebTarget, Set<String>>();

    @Override
    public RestServer createServer(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResteasyWebTarget createClient(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void safeReleaseResource(RestServer server, URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void safeReleaseResource(ResteasyWebTarget client, URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T> void saveEndpoint2Urls(Map<T, Set<String>> map, T endpoint, String protocolKey) {
        Set<String> sets = map.get(endpoint);
        if (sets == null) {
            sets = new HashSet<String>();
            map.put(endpoint, sets);
        }
        sets.add(protocolKey);
    }

    protected abstract RestServer innerCreateServer(URL url);

    protected ResteasyWebTarget innerCreateClient(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
