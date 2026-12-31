package com.alpharip.staffmod.Prototypes.BehaviorBaselineTracker;

/** Immutable caller-supplied observation. */
public final class BehaviorObservation {
    private final String playerId;
    private final String metric;
    private final double value;
    private final long recordedAtMillis;
    private final long sequence;

    public BehaviorObservation(
            String playerId,
            String metric,
            double value,
            long recordedAtMillis,
            long sequence) {
        if (playerId == null || playerId.trim().isEmpty()) {
            throw new IllegalArgumentException("playerId is required");
        }
        if (metric == null || metric.trim().isEmpty()) {
            throw new IllegalArgumentException("metric is required");
        }
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            throw new IllegalArgumentException("value must be finite");
        }
        if (recordedAtMillis < 0L || sequence < 1L) {
            throw new IllegalArgumentException("timestamp and sequence must be non-negative/positive");
        }

        this.playerId = playerId.trim();
        this.metric = metric.trim();
        this.value = value;
        this.recordedAtMillis = recordedAtMillis;
        this.sequence = sequence;
    }

    public String getPlayerId() { return playerId; }
    public String getMetric() { return metric; }
    public double getValue() { return value; }
    public long getRecordedAtMillis() { return recordedAtMillis; }
    public long getSequence() { return sequence; }
}
