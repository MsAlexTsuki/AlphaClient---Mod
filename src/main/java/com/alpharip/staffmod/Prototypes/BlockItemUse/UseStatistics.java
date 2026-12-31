package com.alpharip.staffmod.prototypes.blockitemuse;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Aggregates allowed/denied outcomes and counts by item and action. */
public final class UseStatistics {
    private final long allowed;
    private final long denied;
    private final Map<String, Long> items;
    private final Map<String, Long> actions;

    public UseStatistics(List<UseAuditEntry> entries) {
        long allowedCount = 0L;
        long deniedCount = 0L;
        Map<String, Long> itemCounts = new LinkedHashMap<String, Long>();
        Map<String, Long> actionCounts = new LinkedHashMap<String, Long>();

        if (entries != null) {
            for (UseAuditEntry entry : entries) {
                if (entry == null) {
                    continue;
                }
                if (entry.getDecision() == UseDecision.ALLOW) {
                    allowedCount++;
                } else if (entry.getDecision() == UseDecision.DENY) {
                    deniedCount++;
                }
                increment(itemCounts, entry.getItem());
                if (entry.getAction() != null) {
                    increment(actionCounts, entry.getAction().name());
                }
            }
        }

        allowed = allowedCount;
        denied = deniedCount;
        items = Collections.unmodifiableMap(itemCounts);
        actions = Collections.unmodifiableMap(actionCounts);
    }

    public long getAllowed() {
        return allowed;
    }

    public long getDenied() {
        return denied;
    }

    public Map<String, Long> getItems() {
        return items;
    }

    public Map<String, Long> getActions() {
        return actions;
    }

    private void increment(Map<String, Long> counts, String key) {
        if (key == null || key.trim().isEmpty()) {
            return;
        }
        Long current = counts.get(key);
        counts.put(key, Long.valueOf(current == null ? 1L : current.longValue() + 1L));
    }
}
