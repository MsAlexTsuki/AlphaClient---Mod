package com.alpharip.staffmod.Prototypes.BehaviorClusterer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable point-in-time view of all named clusters. */
public final class BehaviorClusterSnapshot {
    private final List<BehaviorCluster> clusters;
    private final long revision;
    private final long capturedAtMillis;

    public BehaviorClusterSnapshot(
            List<BehaviorCluster> clusters,
            long revision,
            long capturedAtMillis) {
        if (clusters == null || revision < 0L || capturedAtMillis < 0L) {
            throw new IllegalArgumentException("Valid clusters, revision and capture time are required.");
        }
        this.clusters = Collections.unmodifiableList(
                new ArrayList<BehaviorCluster>(clusters));
        this.revision = revision;
        this.capturedAtMillis = capturedAtMillis;
    }

    public List<BehaviorCluster> getClusters() { return clusters; }
    public long getRevision() { return revision; }
    public long getCapturedAtMillis() { return capturedAtMillis; }

    public BehaviorCluster find(String name) {
        if (name == null) {
            return null;
        }
        String key = name.trim();
        for (BehaviorCluster cluster : clusters) {
            if (cluster.getName().equals(key)) {
                return cluster;
            }
        }
        return null;
    }
}
