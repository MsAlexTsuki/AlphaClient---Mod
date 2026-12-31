package com.alpharip.staffmod.prototypes.assisttracker;

public final class DamageContribution {
    private final String attackerId;
    private final String attackerName;
    private final double totalDamage;
    private final long firstDamageAt;
    private final long lastDamageAt;
    private final int hitCount;

    public DamageContribution(String attackerId, String attackerName, double totalDamage,
                              long firstDamageAt, long lastDamageAt, int hitCount) {
        this.attackerId = attackerId;
        this.attackerName = attackerName;
        this.totalDamage = totalDamage;
        this.firstDamageAt = firstDamageAt;
        this.lastDamageAt = lastDamageAt;
        this.hitCount = hitCount;
    }

    public DamageContribution add(DamageEvent event) {
        return new DamageContribution(attackerId, event.getAttackerName(),
                totalDamage + event.getDamage(), Math.min(firstDamageAt, event.getTimestamp()),
                Math.max(lastDamageAt, event.getTimestamp()), hitCount + 1);
    }

    public String getAttackerId() { return attackerId; }
    public String getAttackerName() { return attackerName; }
    public double getTotalDamage() { return totalDamage; }
    public long getFirstDamageAt() { return firstDamageAt; }
    public long getLastDamageAt() { return lastDamageAt; }
    public int getHitCount() { return hitCount; }
}
