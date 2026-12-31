package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Bounded packet-observation history and descriptive statistics. */
public final class PacketAnomalyDashboardService {
    private final PacketAnomalyDashboard dashboard;
    private final List<PacketAnomalyEvent> events = new ArrayList<PacketAnomalyEvent>();
    private final int historyLimit;

    public PacketAnomalyDashboardService(int historyLimit) {
        this(new PacketAnomalyDashboard(), historyLimit);
    }

    public PacketAnomalyDashboardService(PacketAnomalyDashboard dashboard, int historyLimit) {
        if (dashboard == null || historyLimit < 1) {
            throw new IllegalArgumentException("Dashboard and positive history limit are required.");
        }
        this.dashboard = dashboard;
        this.historyLimit = historyLimit;
    }

    public synchronized boolean record(PacketAnomalyEvent event) {
        if (event == null) {
            return false;
        }

        events.add(event);
        while (events.size() > historyLimit) {
            events.remove(0);
        }
        rebuildDashboard();
        return true;
    }

    /** Returns newest-first results, including when no filter is supplied. */
    public synchronized List<PacketAnomalyEvent> query(PacketAnomalyQuery query) {
        List<PacketAnomalyEvent> result = new ArrayList<PacketAnomalyEvent>();
        for (int index = events.size() - 1; index >= 0; index--) {
            PacketAnomalyEvent event = events.get(index);
            if (query == null || query.matches(event)) {
                result.add(event);
                if (query != null && result.size() >= query.getLimit()) {
                    break;
                }
            }
        }
        return Collections.unmodifiableList(result);
    }

    public synchronized PacketAnomalyStatistics statistics() {
        Map<String, Integer> byType = new HashMap<String, Integer>();
        Set<String> players = new HashSet<String>();
        long deviation = 0L;

        for (PacketAnomalyEvent event : events) {
            Integer count = byType.get(event.getPacketType());
            byType.put(
                    event.getPacketType(),
                    Integer.valueOf(count == null ? 1 : count.intValue() + 1));
            players.add(event.getPlayerId());

            long current = event.getAbsoluteDeviation();
            deviation = Long.MAX_VALUE - deviation < current
                    ? Long.MAX_VALUE
                    : deviation + current;
        }

        return new PacketAnomalyStatistics(events.size(), players.size(), deviation, byType);
    }

    public synchronized void clear() {
        events.clear();
        dashboard.clearEntries();
    }

    public PacketAnomalyDashboard getDashboard() {
        return dashboard;
    }

    private void rebuildDashboard() {
        dashboard.clearEntries();
        for (PacketAnomalyEvent event : events) {
            dashboard.addEntry(event.getPlayerId() + ":" + event.getPacketType()
                    + " observed=" + event.getObservedValue()
                    + " expected=" + event.getExpectedValue());
        }
    }
}
