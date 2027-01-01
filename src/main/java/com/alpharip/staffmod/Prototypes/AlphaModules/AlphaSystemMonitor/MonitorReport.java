package com.alpharip.staffmod.Prototypes.AlphaSystemMonitor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class MonitorReport {
    private final MetricSnapshot latest;
    private final List<MetricAlert> alerts;
    public MonitorReport(MetricSnapshot latest, List<MetricAlert> alerts) {
        this.latest = latest;
        this.alerts = Collections.unmodifiableList(new ArrayList<MetricAlert>(alerts));
    }
    public MetricSnapshot getLatest() { return latest; }
    public List<MetricAlert> getAlerts() { return alerts; }
}
