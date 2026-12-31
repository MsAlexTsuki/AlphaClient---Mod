package com.alpharip.staffmod.prototypes.assisttracker;

public final class DamageEvent {
    private final String victimId;
    private final String victimName;
    private final String attackerId;
    private final String attackerName;
    private final double damage;
    private final long timestamp;

    public DamageEvent(String victimId, String victimName, String attackerId,
                       String attackerName, double damage, long timestamp) {
        this.victimId = victimId;
        this.victimName = victimName;
        this.attackerId = attackerId;
        this.attackerName = attackerName;
        this.damage = damage;
        this.timestamp = timestamp;
    }

    public String getVictimId() { return victimId; }
    public String getVictimName() { return victimName; }
    public String getAttackerId() { return attackerId; }
    public String getAttackerName() { return attackerName; }
    public double getDamage() { return damage; }
    public long getTimestamp() { return timestamp; }
}
