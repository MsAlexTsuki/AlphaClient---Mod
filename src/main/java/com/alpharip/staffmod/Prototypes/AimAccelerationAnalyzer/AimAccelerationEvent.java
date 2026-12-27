package com.alpharip.staffmod.Prototypes.AimAccelerationAnalyzer;

public final class AimAccelerationEvent {
    private final AimAccelerationEventType type;
    private final long timestamp;
    private final String detail;
    public AimAccelerationEvent(AimAccelerationEventType type, long timestamp, String detail) {
        this.type = type; this.timestamp = timestamp; this.detail = detail;
    }
    public AimAccelerationEventType getType() { return type; }
    public long getTimestamp() { return timestamp; }
    public String getDetail() { return detail; }
}
