package com.alpharip.staffmod.Prototypes.AimAccelerationAnalyzer;

public final class AimAccelerationAnomaly {
    private final long timestamp;
    private final double previousValue, currentValue, absoluteChange;
    public AimAccelerationAnomaly(long timestamp, double previousValue, double currentValue) {
        this.timestamp = timestamp; this.previousValue = previousValue; this.currentValue = currentValue;
        this.absoluteChange = Math.abs(currentValue - previousValue);
    }
    public long getTimestamp() { return timestamp; }
    public double getPreviousValue() { return previousValue; }
    public double getCurrentValue() { return currentValue; }
    public double getAbsoluteChange() { return absoluteChange; }
}
