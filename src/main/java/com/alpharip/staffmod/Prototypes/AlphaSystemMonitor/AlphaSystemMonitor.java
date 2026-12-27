package com.alpharip.staffmod.Prototypes.AlphaSystemMonitor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** StaffOps system-monitoring prototype facade. Sampling is explicitly triggered by the host. */
public final class AlphaSystemMonitor {
    private boolean enabled = true;
    private final List<String> records = new ArrayList<String>();
    private final MonitorSettings settings;
    private final MonitorService service;

    public AlphaSystemMonitor() { this(MonitorSettings.defaults(), null); }
    public AlphaSystemMonitor(MonitorSettings settings, SystemMetricsProvider provider) {
        if (settings == null || provider == null) throw new IllegalArgumentException("settings and provider are required");
        this.settings = settings;
        SystemMetricsProvider selectedProvider = provider == null
                ? new JvmSystemMetricsProvider(settings.isCollectDiskMetrics()) : provider;
        this.service = new MonitorService(selectedProvider, settings);
    }
    public synchronized boolean isEnabled() { return enabled; }
    public synchronized void setEnabled(boolean enabled) { this.enabled = enabled; }
    public synchronized void addRecord(String record) { if (record != null) records.add(record); }
    public synchronized List<String> getRecords() {
        return Collections.unmodifiableList(new ArrayList<String>(records));
    }
    public synchronized void clearRecords() { records.clear(); }
    public MonitorSettings getSettings() { return settings; }
    public MonitorService getService() { return service; }
    public MetricSnapshot sample() {
        synchronized (this) { if (!enabled) return null; }
        return service.sample();
    }
}
