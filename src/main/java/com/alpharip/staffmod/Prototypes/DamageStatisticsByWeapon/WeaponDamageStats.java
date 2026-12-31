package com.alpharip.staffmod.prototypes.damagestatisticsbyweapon;

/** Immutable aggregate for a single weapon. */
public final class WeaponDamageStats {
    private final String weaponId;
    private final String weaponName;
    private final int hits;
    private final int criticalHits;
    private final double totalDamage;
    private final double highestHit;

    WeaponDamageStats(String weaponId, String weaponName, int hits, int criticalHits,
                      double totalDamage, double highestHit) {
        this.weaponId = weaponId;
        this.weaponName = weaponName;
        this.hits = hits;
        this.criticalHits = criticalHits;
        this.totalDamage = totalDamage;
        this.highestHit = highestHit;
    }

    public String getWeaponId() { return weaponId; }
    public String getWeaponName() { return weaponName; }
    public int getHits() { return hits; }
    public int getCriticalHits() { return criticalHits; }
    public double getTotalDamage() { return totalDamage; }
    public double getHighestHit() { return highestHit; }
    public double getAverageDamage() { return hits == 0 ? 0.0D : totalDamage / hits; }
}
