package com.alpharip.staffmod.staffops.ideas;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Immutable packet observation statistics. */
public final class PacketAnomalyStatistics {
    private final int eventCount;
    private final int distinctPlayers;
    private final long totalAbsoluteDeviation;
    private final Map<String, Integer> byPacketType;

    public PacketAnomalyStatistics(
            int eventCount,
            int distinctPlayers,
            long totalAbsoluteDeviation,
            Map<String, Integer> byPacketType) {
        this.eventCount = eventCount;
        this.distinctPlayers = distinctPlayers;
        this.totalAbsoluteDeviation = totalAbsoluteDeviation;
        this.byPacketType = Collections.unmodifiableMap(
                new LinkedHashMap<String, Integer>(byPacketType));
    }

    public int getEventCount() { return eventCount; }
    public int getDistinctPlayers() { return distinctPlayers; }
    public long getTotalAbsoluteDeviation() { return totalAbsoluteDeviation; }
    public Map<String, Integer> getByPacketType() { return byPacketType; }
}
