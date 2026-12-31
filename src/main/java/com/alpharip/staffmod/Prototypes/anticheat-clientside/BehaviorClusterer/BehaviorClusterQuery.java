package com.alpharip.staffmod.Prototypes.BehaviorClusterer;

/** Optional exact-match filters; null fields mean that the field is not filtered. */
public final class BehaviorClusterQuery {
    private final String clusterName;
    private final String labelContains;

    public BehaviorClusterQuery(String clusterName, String labelContains) {
        this.clusterName = clusterName == null ? null : clusterName.trim();
        this.labelContains = labelContains == null ? null : labelContains.trim();
    }

    public String getClusterName() { return clusterName; }
    public String getLabelContains() { return labelContains; }

    public boolean matches(BehaviorClusterEntry entry) {
        return entry != null
                && (clusterName == null || clusterName.equals(entry.getClusterName()))
                && (labelContains == null || entry.getLabel().contains(labelContains));
    }
}
