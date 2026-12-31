package com.alpharip.staffmod.Prototypes.AlphaSystemMonitor;

public final class MetricValue {
    private final MetricType type;
    private final double value;
    private final String unit;
    public MetricValue(MetricType type, double value) {
        if (type == null) throw new IllegalArgumentException("type is required");
        if (Double.isNaN(value) || Double.isInfinite(value)) throw new IllegalArgumentException("value must be finite");
        this.type = type; this.value = value; this.unit = type.getUnit();
    }
    public MetricType getType() { return type; }
    public double getValue() { return value; }
    public String getUnit() { return unit; }
}
