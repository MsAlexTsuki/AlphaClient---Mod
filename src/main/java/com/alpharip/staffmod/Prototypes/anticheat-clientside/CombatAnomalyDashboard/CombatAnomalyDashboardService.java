package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Bounded combat-anomaly event history and summary service. */
public final class CombatAnomalyDashboardService {
    private final CombatAnomalyDashboard dashboard;
    private final List<CombatAnomalyEvent> events = new ArrayList<CombatAnomalyEvent>();
    private final int historyLimit;

    public CombatAnomalyDashboardService(int historyLimit) {
        this(new CombatAnomalyDashboard(), historyLimit);
    }

    public CombatAnomalyDashboardService(CombatAnomalyDashboard dashboard, int historyLimit) {
        if (dashboard == null || historyLimit < 1) {
            throw new IllegalArgumentException("Dashboard and positive history limit are required.");
        }
        this.dashboard = dashboard;
        this.historyLimit = historyLimit;
    }

    public synchronized boolean record(CombatAnomalyEvent event) {
        if (event == null) {
            return false;
        }
        dashboard.increment(event.getType());
        events.add(event);
        while (events.size() > historyLimit) {
            events.remove(0);
        }
        return true;
    }

    public synchronized List<CombatAnomalyEvent> query(CombatAnomalyQuery query) {
        if (query == null) {
            return Collections.unmodifiableList(new ArrayList<CombatAnomalyEvent>(events));
        }
        List<CombatAnomalyEvent> result = new ArrayList<CombatAnomalyEvent>();
        for (int index = events.size() - 1; index >= 0 && result.size() < query.getLimit(); index--) {
            CombatAnomalyEvent event = events.get(index);
            if (query.matches(event)) {
                result.add(event);
            }
        }
        return Collections.unmodifiableList(result);
    }

    public synchronized CombatAnomalyStatistics statistics() {
        Map<String, Integer> byType = new HashMap<String, Integer>();
        Set<String> players = new HashSet<String>();
        for (CombatAnomalyEvent event : events) {
            Integer count = byType.get(event.getType());
            byType.put(event.getType(), Integer.valueOf(count == null ? 1 : count.intValue() + 1));
            players.add(event.getPlayerId());
        }
        return new CombatAnomalyStatistics(events.size(), players.size(), byType);
    }

    public synchronized void clear() {
        events.clear();
        dashboard.clear();
    }

    public CombatAnomalyDashboard getDashboard() {
        return dashboard;
    }
}
