package com.alpharip.staffmod.prototypes.damagestatisticsbyweapon;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable snapshot of the aggregated weapon statistics. */
public final class WeaponDamageSummary {
    private final List<WeaponDamageStats> weapons;
    private final int totalHits;
    private final int totalCriticalHits;
    private final double totalDamage;

    WeaponDamageSummary(List<WeaponDamageStats> weapons, int totalHits,
                        int totalCriticalHits, double totalDamage) {
        this.weapons = Collections.unmodifiableList(new ArrayList<WeaponDamageStats>(weapons));
        this.totalHits = totalHits;
        this.totalCriticalHits = totalCriticalHits;
        this.totalDamage = totalDamage;
    }

    public List<WeaponDamageStats> getWeapons() { return weapons; }
    public int getTotalHits() { return totalHits; }
    public int getTotalCriticalHits() { return totalCriticalHits; }
    public double getTotalDamage() { return totalDamage; }
}
