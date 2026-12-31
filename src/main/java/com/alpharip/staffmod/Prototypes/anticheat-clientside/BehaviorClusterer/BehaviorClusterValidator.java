package com.alpharip.staffmod.Prototypes.BehaviorClusterer;
/** Mirrors the original non-null/non-blank validation and trim normalization. */
public final class BehaviorClusterValidator {
    public BehaviorClusterValidation validate(String clusterName, String label) {
        if (clusterName == null || clusterName.trim().isEmpty())
        return BehaviorClusterValidation.invalid("INVALID_CLUSTER_NAME", "Cluster name must not be null or blank.");
        if (label == null || label.trim().isEmpty())
        return BehaviorClusterValidation.invalid("INVALID_LABEL", "Behavior label must not be null or blank.");
        return BehaviorClusterValidation.valid();
    }
    public String normalize(String value) {
        return value == null ? null : value.trim();
    }
}
