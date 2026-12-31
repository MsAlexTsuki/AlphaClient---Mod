package com.alpharip.staffmod.Prototypes.AlphaSystemMonitor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class MetricThresholdEvaluator {
    private final List<MetricThreshold> thresholds;
    public MetricThresholdEvaluator(List<MetricThreshold> thresholds) {
        this.thresholds = thresholds == null ? Collections.<MetricThreshold>emptyList()
                : Collections.unmodifiableList(new ArrayList<MetricThreshold>(thresholds));
    }
    public List<MetricAlert> evaluate(MetricSnapshot snapshot) {
        List<MetricAlert> alerts = new ArrayList<MetricAlert>();
        if (snapshot == null) return alerts;
        for (MetricThreshold threshold : thresholds) {
            MetricValue value = snapshot.get(threshold.getMetric());
            if (value != null && threshold.isTriggeredBy(value.getValue()))
                alerts.add(new MetricAlert(value.getType(), value.getValue(), threshold.getThreshold(),
                        threshold.getSeverity(), snapshot.getCapturedAt()));
        }
        return Collections.unmodifiableList(alerts);
    }
}
