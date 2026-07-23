package com.weibo.api.motan.cluster.group;

import com.weibo.api.motan.cluster.Cluster;
import com.weibo.api.motan.common.URLParamType;
import com.weibo.api.motan.core.extension.ExtensionLoader;
import com.weibo.api.motan.exception.MotanServiceException;
import com.weibo.api.motan.rpc.Referer;
import com.weibo.api.motan.rpc.Request;
import com.weibo.api.motan.rpc.Response;
import com.weibo.api.motan.rpc.URL;
import com.weibo.api.motan.switcher.Switcher;
import com.weibo.api.motan.util.LoggerUtil;
import com.weibo.api.motan.util.MathUtil;
import com.weibo.api.motan.util.MotanSwitcherUtil;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class DefaultClusterGroup<T> implements ClusterGroup<T> {

    public static final String BACKUP_CLUSTER_SWITCHER_NAME = "feature.motan.backup.cluster.enable";

    protected static final String NO_REFERER_EXCEPTION_MESSAGE = "No available referers";

    protected static Switcher BACKUP_CLUSTER_SWITCHER = null;

    protected ClusterSelector<T> selector;

    protected Cluster<T> masterCluster;

    protected List<Cluster<T>> backupClusters;

    protected List<Cluster<T>> sandboxClusters;

    protected List<Cluster<T>> greyClusters;

    protected AtomicInteger backupIndex;

    static {
        if (MotanSwitcherUtil.canHoldSwitcher()) {
            BACKUP_CLUSTER_SWITCHER = MotanSwitcherUtil.getOrInitSwitcher(BACKUP_CLUSTER_SWITCHER_NAME, true);
        } else {
            MotanSwitcherUtil.initSwitcher(BACKUP_CLUSTER_SWITCHER_NAME, true);
        }
    }

    public DefaultClusterGroup(Cluster<T> masterCluster) {
        this.masterCluster = masterCluster;
    }

    @Override
    public Response call(Request request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void destroy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAvailable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<T> getInterface() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String desc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public URL getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Cluster<T> getMasterCluster() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Cluster<T>> getBackupClusters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBackupClusters(List<Cluster<T>> backupClusters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Cluster<T>> getSandboxClusters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSandboxClusters(List<Cluster<T>> sandboxClusters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Cluster<T>> getGreyClusters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGreyClusters(List<Cluster<T>> greyClusters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String clustersToString(List<Cluster<T>> clusters) {
        if (clusters == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (Cluster<T> cluster : clusters) {
            clusterToString(cluster, sb);
            sb.append(",");
        }
        if (clusters.size() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        sb.append("]");
        return sb.toString();
    }

    private String clusterToString(Cluster<T> cluster) {
        if (cluster == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        clusterToString(cluster, sb);
        return sb.toString();
    }

    private void clusterToString(Cluster<T> cluster, StringBuilder sb) {
        if (cluster == null) {
            return;
        }
        List<Referer<T>> referers = cluster.getReferers();
        sb.append("[");
        if (referers != null) {
            for (Referer<T> refer : referers) {
                sb.append("{").append(refer.getUrl().toSimpleString()).append(", available:").append(refer.isAvailable()).append("}").append(",");
            }
            if (referers.size() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
        }
        sb.append("]");
    }
}
