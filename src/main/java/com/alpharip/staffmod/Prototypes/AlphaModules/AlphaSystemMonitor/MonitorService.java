package com.alpharip.staffmod.Prototypes.AlphaSystemMonitor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Synchronous sampling service; the host owns scheduling and thread selection. */
public final class MonitorService {
    private final SystemMetricsProvider provider;
    private final MetricHistory history;
    private final MetricThresholdEvaluator evaluator;
    private final MetricFormatter formatter = new MetricFormatter();
    private volatile MonitorState state = MonitorState.IDLE;
    private volatile String lastError = "";
    private volatile List<MetricAlert> latestAlerts = Collections.emptyList();
    public MonitorService(SystemMetricsProvider provider, MonitorSettings settings) {
        if (provider == null || settings == null) throw new IllegalArgumentException("provider and settings are required");
        this.provider = provider;
        this.history = new MetricHistory(settings.getHistoryLimit());
        List<MetricThreshold> defaults = new ArrayList<MetricThreshold>();
        defaults.add(new MetricThreshold(MetricType.HEAP_USED_BYTES, 512d * 1024d * 1024d,
                MetricThreshold.Direction.ABOVE, AlertSeverity.WARNING));
        defaults.add(new MetricThreshold(MetricType.PROCESS_CPU_LOAD, 0.90d,
                MetricThreshold.Direction.ABOVE, AlertSeverity.WARNING));
        this.evaluator = new MetricThresholdEvaluator(defaults);
    }
    public synchronized MetricSnapshot sample() {
        state = MonitorState.COLLECTING;
        try {
            MetricSnapshot snapshot = provider.collect();
            if (snapshot == null) throw new IllegalStateException("Metrics provider returned no snapshot");
            history.add(snapshot);
            latestAlerts = evaluator.evaluate(snapshot);
            lastError = "";
            state = MonitorState.READY;
            return snapshot;
        } catch (RuntimeException ex) {
            lastError = ex.getClass().getSimpleName() + ": " + safeMessage(ex);
            state = MonitorState.ERROR;
            return null;
        }
    }
    private static String safeMessage(Exception ex) {
        return ex.getMessage() == null ? "No details" : ex.getMessage();
    }
    public MetricHistory getHistory() { return history; }
    public MonitorState getState() { return state; }
    public String getLastError() { return lastError; }
    public List<MetricAlert> getLatestAlerts() { return latestAlerts; }
    public MonitorReport getReport() { return new MonitorReport(history.getLatest(), latestAlerts); }
    public MetricFormatter getFormatter() { return formatter; }
}
