package com.alpharip.staffmod.Prototypes.AlphaSystemMonitor;

public final class MetricThreshold {
    public enum Direction { ABOVE, BELOW }
    private final MetricType metric;
    private final double threshold;
    private final Direction direction;
    private final AlertSeverity severity;
    public MetricThreshold(MetricType metric, double threshold, Direction direction, AlertSeverity severity) {
        if (metric == null || direction == null || severity == null) throw new IllegalArgumentException("Threshold fields are required");
        if (Double.isNaN(threshold) || Double.isInfinite(threshold)) throw new IllegalArgumentException("threshold must be finite");
        this.metric = metric; this.threshold = threshold; this.direction = direction; this.severity = severity;
    }
    public MetricType getMetric() { return metric; }
    public double getThreshold() { return threshold; }
    public Direction getDirection() { return direction; }
    public AlertSeverity getSeverity() { return severity; }
    public boolean isTriggeredBy(double value) {
        return direction == Direction.ABOVE ? value >= threshold : value <= threshold;
    }
}
