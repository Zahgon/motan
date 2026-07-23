package com.weibo.api.motan.cluster.group;

import com.weibo.api.motan.cluster.Cluster;
import com.weibo.api.motan.common.MotanConstants;
import com.weibo.api.motan.core.extension.SpiMeta;
import com.weibo.api.motan.exception.MotanFrameworkException;
import com.weibo.api.motan.rpc.Request;
import com.weibo.api.motan.util.CollectionUtil;
import java.util.List;

@SpiMeta(name = "default")
public class DefaultClusterSelector<T> implements ClusterSelector<T> {

    public static final String DEFAULT_ROUTE_GROUP_SANDBOX = "sandbox";

    protected ClusterGroup<T> clusterGroup;

    // Default sandbox cluster
    protected Cluster<T> defaultSandboxCluster;

    // Default grey cluster
    protected Cluster<T> defaultGreyCluster;

    @Override
    public Cluster<T> select(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void init(ClusterGroup<T> clusterGroup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void destroy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
