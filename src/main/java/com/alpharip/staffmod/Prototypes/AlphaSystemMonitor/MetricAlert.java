package com.alpharip.staffmod.Prototypes.AlphaSystemMonitor;

public final class MetricAlert {
    private final MetricType metric;
    private final double actualValue, threshold;
    private final AlertSeverity severity;
    private final long createdAt;
    public MetricAlert(MetricType metric, double actualValue, double threshold, AlertSeverity severity, long createdAt) {
        this.metric = metric; this.actualValue = actualValue; this.threshold = threshold;
        this.severity = severity; this.createdAt = createdAt;
    }
    public MetricType getMetric() { return metric; }
    public double getActualValue() { return actualValue; }
    public double getThreshold() { return threshold; }
    public AlertSeverity getSeverity() { return severity; }
    public long getCreatedAt() { return createdAt; }
}
