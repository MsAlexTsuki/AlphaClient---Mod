package com.alpharip.staffmod.Prototypes.AlphaSystemMonitor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
public final class MetricSnapshot {
    private final long capturedAt;
    private final SystemIdentity identity;
    private final Map<MetricType, MetricValue> values;
    public MetricSnapshot(long capturedAt, SystemIdentity identity, List<MetricValue> values) {
        if (capturedAt < 0L || identity == null || values == null) throw new IllegalArgumentException("Invalid snapshot");
        this.capturedAt = capturedAt; this.identity = identity;
        EnumMap<MetricType, MetricValue> copy = new EnumMap<MetricType, MetricValue>(MetricType.class);
        for (MetricValue value : values) if (value != null) copy.put(value.getType(), value);
        this.values = Collections.unmodifiableMap(copy);
    }
    public long getCapturedAt() { return capturedAt; }
    public SystemIdentity getIdentity() { return identity; }
    public MetricValue get(MetricType type) { return values.get(type); }
    public Map<MetricType, MetricValue> getValues() { return values; }
    public List<MetricValue> asList() { return Collections.unmodifiableList(new ArrayList<MetricValue>(values.values())); }
}
