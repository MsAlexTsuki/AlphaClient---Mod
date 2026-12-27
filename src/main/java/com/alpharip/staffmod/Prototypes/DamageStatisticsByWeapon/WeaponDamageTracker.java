package com.alpharip.staffmod.prototypes.damagestatisticsbyweapon;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Bounded in-memory event history and per-weapon aggregation. */
public final class WeaponDamageTracker {
    private static final int DEFAULT_HISTORY_LIMIT = 500;
    private final int historyLimit;
    private final List<WeaponDamageRecord> history = new ArrayList<WeaponDamageRecord>();

    public WeaponDamageTracker() { this(DEFAULT_HISTORY_LIMIT); }

    public WeaponDamageTracker(int historyLimit) {
        this.historyLimit = Math.max(1, historyLimit);
    }

    public synchronized boolean record(WeaponDamageRecord record) {
        if (record == null) return false;
        history.add(record);
        while (history.size() > historyLimit) history.remove(0);
        return true;
    }

    public synchronized List<WeaponDamageRecord> getHistory() {
        return Collections.unmodifiableList(new ArrayList<WeaponDamageRecord>(history));
    }

    public synchronized void clear() { history.clear(); }
    public synchronized int size() { return history.size(); }

    public synchronized WeaponDamageSummary summarize(boolean criticalOnly) {
        Map<String, MutableStats> grouped = new LinkedHashMap<String, MutableStats>();
        int totalHits = 0;
        int criticalHits = 0;
        double totalDamage = 0.0D;

        for (WeaponDamageRecord record : history) {
            if (criticalOnly && !record.isCritical()) continue;
            MutableStats stats = grouped.get(record.getWeaponId());
            if (stats == null) {
                stats = new MutableStats(record.getWeaponId(), record.getWeaponName());
                grouped.put(record.getWeaponId(), stats);
            }
            stats.add(record);
            totalHits++;
            if (record.isCritical()) criticalHits++;
            totalDamage += record.getDamage();
        }

        List<WeaponDamageStats> result = new ArrayList<WeaponDamageStats>();
        for (MutableStats stats : grouped.values()) result.add(stats.toImmutable());
        Collections.sort(result, new Comparator<WeaponDamageStats>() {
            @Override public int compare(WeaponDamageStats left, WeaponDamageStats right) {
                int damageOrder = Double.compare(right.getTotalDamage(), left.getTotalDamage());
                if (damageOrder != 0) return damageOrder;
                return left.getWeaponName().compareToIgnoreCase(right.getWeaponName());
            }
        });
        return new WeaponDamageSummary(result, totalHits, criticalHits, totalDamage);
    }

    private static final class MutableStats {
        private final String id;
        private final String name;
        private int hits;
        private int criticalHits;
        private double total;
        private double highest;

        private MutableStats(String id, String name) { this.id = id; this.name = name; }
        private void add(WeaponDamageRecord record) {
            hits++;
            if (record.isCritical()) criticalHits++;
            total += record.getDamage();
            highest = Math.max(highest, record.getDamage());
        }
        private WeaponDamageStats toImmutable() {
            return new WeaponDamageStats(id, name, hits, criticalHits, total, highest);
        }
    }
}
