package com.alpharip.staffmod.prototypes.damagestatisticsbyweapon;

/**
 * Standalone entry point for the Damage Statistics by Weapon prototype.
 * This class is deliberately not registered with the live client.
 */
public final class DamageStatisticsByWeapon {
    private boolean enabled = true;
    private String filter = "all";
    private final WeaponDamageTracker tracker = new WeaponDamageTracker();

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }

    /** Supported values: "all" and "critical". Unknown values fall back to "all". */
    public String getFilter() { return filter; }
    public void setFilter(String filter) {
        this.filter = "critical".equalsIgnoreCase(filter) ? "critical" : "all";
    }

    public WeaponDamageTracker getTracker() { return tracker; }

    public WeaponDamageSummary getSummary() {
        return tracker.summarize("critical".equals(filter));
    }
}
