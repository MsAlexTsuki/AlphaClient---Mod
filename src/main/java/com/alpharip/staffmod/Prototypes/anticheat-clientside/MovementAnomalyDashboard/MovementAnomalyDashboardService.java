package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Bounded movement-observation history and descriptive statistics. */
public final class MovementAnomalyDashboardService {
    private final MovementAnomalyDashboard dashboard;
    private final List<MovementAnomalyEvent> events = new ArrayList<MovementAnomalyEvent>();
    private final int historyLimit;

    public MovementAnomalyDashboardService(int historyLimit) {
        this(new MovementAnomalyDashboard(), historyLimit);
    }

    public MovementAnomalyDashboardService(MovementAnomalyDashboard dashboard, int historyLimit) {
        if (dashboard == null || historyLimit < 1) {
            throw new IllegalArgumentException("Dashboard and positive history limit are required.");
        }
        this.dashboard = dashboard;
        this.historyLimit = historyLimit;
    }

    public synchronized boolean record(MovementAnomalyEvent event) {
        if (event == null) {
            return false;
        }
        dashboard.addEntry(event.getPlayerId() + ":" + event.getMetric()
                + " observed=" + event.getObserved()
                + " baseline=" + event.getBaseline());
        events.add(event);
        while (events.size() > historyLimit) {
            events.remove(0);
        }
        return true;
    }

    public synchronized List<MovementAnomalyEvent> query(MovementAnomalyQuery query) {
        if (query == null) {
            return Collections.unmodifiableList(new ArrayList<MovementAnomalyEvent>(events));
        }
        List<MovementAnomalyEvent> result = new ArrayList<MovementAnomalyEvent>();
        for (int index = events.size() - 1; index >= 0 && result.size() < query.getLimit(); index--) {
            MovementAnomalyEvent event = events.get(index);
            if (query.matches(event)) {
                result.add(event);
            }
        }
        return Collections.unmodifiableList(result);
    }

    public synchronized MovementAnomalyStatistics statistics() {
        Map<String, Integer> byMetric = new HashMap<String, Integer>();
        Set<String> players = new HashSet<String>();
        double deviationTotal = 0.0D;
        for (MovementAnomalyEvent event : events) {
            Integer count = byMetric.get(event.getMetric());
            byMetric.put(event.getMetric(), Integer.valueOf(count == null ? 1 : count.intValue() + 1));
            players.add(event.getPlayerId());
            deviationTotal += event.getAbsoluteDeviation();
        }
        double mean = events.isEmpty() ? 0.0D : deviationTotal / events.size();
        return new MovementAnomalyStatistics(events.size(), players.size(), mean, byMetric);
    }

    public synchronized void clear() {
        events.clear();
        dashboard.clearEntries();
    }

    public MovementAnomalyDashboard getDashboard() {
        return dashboard;
    }
}
