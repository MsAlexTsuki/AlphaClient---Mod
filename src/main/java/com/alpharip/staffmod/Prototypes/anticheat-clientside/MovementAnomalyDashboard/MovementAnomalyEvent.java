package com.alpharip.staffmod.staffops.ideas;

/** Caller-supplied movement metric observation and baseline comparison. */
public final class MovementAnomalyEvent {
    private final String playerId;
    private final String metric;
    private final double observed;
    private final double baseline;
    private final long timestampMillis;

    public MovementAnomalyEvent(
            String playerId,
            String metric,
            double observed,
            double baseline,
            long timestampMillis) {
        if (playerId == null || playerId.trim().isEmpty()
                || metric == null || metric.trim().isEmpty()
                || !finite(observed) || !finite(baseline) || timestampMillis < 0L) {
            throw new IllegalArgumentException("Invalid movement observation.");
        }
        this.playerId = playerId.trim();
        this.metric = metric.trim();
        this.observed = observed;
        this.baseline = baseline;
        this.timestampMillis = timestampMillis;
    }

    public String getPlayerId() { return playerId; }
    public String getMetric() { return metric; }
    public double getObserved() { return observed; }
    public double getBaseline() { return baseline; }
    public long getTimestampMillis() { return timestampMillis; }
    public double getAbsoluteDeviation() { return Math.abs(observed - baseline); }

    private boolean finite(double value) {
        return !Double.isNaN(value) && !Double.isInfinite(value);
    }
}
