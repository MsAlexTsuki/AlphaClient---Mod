package com.alpharip.staffmod.prototypes.damagenumbers;

public final class DamageNumberEvent {
    private final String targetId, targetName;
    private final double amount, x, y, z;
    private final DamageNumberType type;
    private final long timestamp;
    public DamageNumberEvent(String targetId, String targetName, double amount, DamageNumberType type,
                             double x, double y, double z, long timestamp) {
        this.targetId = targetId; this.targetName = targetName; this.amount = amount;
        this.type = type; this.x = x; this.y = y; this.z = z; this.timestamp = timestamp;
    }
    public String getTargetId() { return targetId; }
    public String getTargetName() { return targetName; }
    public double getAmount() { return amount; }
    public DamageNumberType getType() { return type; }
    public double getX() { return x; }
    public double getY() { return y; }
    public double getZ() { return z; }
    public long getTimestamp() { return timestamp; }
}