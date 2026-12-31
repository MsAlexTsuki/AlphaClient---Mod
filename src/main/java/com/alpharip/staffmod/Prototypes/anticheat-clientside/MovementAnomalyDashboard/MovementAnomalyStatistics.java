package com.alpharip.staffmod.staffops.ideas;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Immutable movement observation statistics. */
public final class MovementAnomalyStatistics {
    private final int eventCount;
    private final int distinctPlayers;
    private final double meanAbsoluteDeviation;
    private final Map<String, Integer> byMetric;

    public MovementAnomalyStatistics(
            int eventCount,
            int distinctPlayers,
            double meanAbsoluteDeviation,
            Map<String, Integer> byMetric) {
        this.eventCount = eventCount;
        this.distinctPlayers = distinctPlayers;
        this.meanAbsoluteDeviation = meanAbsoluteDeviation;
        this.byMetric = Collections.unmodifiableMap(new LinkedHashMap<String, Integer>(byMetric));
    }

    public int getEventCount() { return eventCount; }
    public int getDistinctPlayers() { return distinctPlayers; }
    public double getMeanAbsoluteDeviation() { return meanAbsoluteDeviation; }
    public Map<String, Integer> getByMetric() { return byMetric; }
}
