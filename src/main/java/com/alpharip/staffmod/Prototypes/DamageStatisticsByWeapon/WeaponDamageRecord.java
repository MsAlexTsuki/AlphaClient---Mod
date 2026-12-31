package com.alpharip.staffmod.prototypes.damagestatisticsbyweapon;

/** One locally recorded damage event attributed to a weapon. */
public final class WeaponDamageRecord {
    private final String weaponId;
    private final String weaponName;
    private final double damage;
    private final boolean critical;
    private final long timestamp;

    public WeaponDamageRecord(String weaponId, String weaponName, double damage,
                              boolean critical, long timestamp) {
        if (weaponId == null || weaponId.trim().isEmpty())
            throw new IllegalArgumentException("weaponId must not be blank");
        if (weaponName == null || weaponName.trim().isEmpty())
            throw new IllegalArgumentException("weaponName must not be blank");
        if (Double.isNaN(damage) || Double.isInfinite(damage) || damage <= 0.0D)
            throw new IllegalArgumentException("damage must be a finite positive value");
        if (timestamp < 0L) throw new IllegalArgumentException("timestamp must not be negative");
        this.weaponId = weaponId.trim();
        this.weaponName = weaponName.trim();
        this.damage = damage;
        this.critical = critical;
        this.timestamp = timestamp;
    }

    public String getWeaponId() { return weaponId; }
    public String getWeaponName() { return weaponName; }
    public double getDamage() { return damage; }
    public boolean isCritical() { return critical; }
    public long getTimestamp() { return timestamp; }
}
