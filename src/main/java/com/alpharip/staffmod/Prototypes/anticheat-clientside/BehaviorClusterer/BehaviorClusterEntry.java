package com.alpharip.staffmod.Prototypes.BehaviorClusterer;

/** Immutable occurrence of a caller-supplied label in a named cluster. */
public final class BehaviorClusterEntry {
    private final String clusterName;
    private final String label;
    private final long sequence;
    private final long recordedAtMillis;

    public BehaviorClusterEntry(
            String clusterName,
            String label,
            long sequence,
            long recordedAtMillis) {
        if (clusterName == null || clusterName.trim().isEmpty()) {
            throw new IllegalArgumentException("clusterName is required");
        }
        if (label == null || label.trim().isEmpty()) {
            throw new IllegalArgumentException("label is required");
        }
        if (sequence < 1L || recordedAtMillis < 0L) {
            throw new IllegalArgumentException("sequence and timestamp are invalid");
        }

        this.clusterName = clusterName.trim();
        this.label = label.trim();
        this.sequence = sequence;
        this.recordedAtMillis = recordedAtMillis;
    }

    public String getClusterName() { return clusterName; }
    public String getLabel() { return label; }
    public long getSequence() { return sequence; }
    public long getRecordedAtMillis() { return recordedAtMillis; }
}
