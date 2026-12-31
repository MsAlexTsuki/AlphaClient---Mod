package com.alpharip.staffmod.staffops.ideas;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Immutable counts by anomaly type and distinct observed player. */
public final class CombatAnomalyStatistics {
    private final int totalEvents;
    private final int distinctPlayers;
    private final Map<String, Integer> byType;

    public CombatAnomalyStatistics(int totalEvents, int distinctPlayers, Map<String, Integer> byType) {
        this.totalEvents = totalEvents;
        this.distinctPlayers = distinctPlayers;
        this.byType = Collections.unmodifiableMap(new LinkedHashMap<String, Integer>(byType));
    }

    public int getTotalEvents() { return totalEvents; }
    public int getDistinctPlayers() { return distinctPlayers; }
    public Map<String, Integer> getByType() { return byType; }
}
