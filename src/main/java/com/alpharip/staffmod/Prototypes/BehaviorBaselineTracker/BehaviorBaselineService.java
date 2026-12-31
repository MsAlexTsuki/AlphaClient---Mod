package com.alpharip.staffmod.Prototypes.BehaviorBaselineTracker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Coordinates collection, snapshots, filtering, and descriptive baseline calculations. */
public final class BehaviorBaselineService {
    private final BehaviorBaselineStore store;
    private long revision;
    private long sequence;
    private final BehaviorBaselineCalculator calculator = new BehaviorBaselineCalculator();

    public BehaviorBaselineService() { this(new InMemoryBehaviorBaselineStore()); }
    public BehaviorBaselineService(BehaviorBaselineStore store) {
        if (store == null) throw new IllegalArgumentException("store is required");
        this.store=store;
    }

    public synchronized boolean record(String playerId, String metric, double value) {
        if (playerId == null || playerId.trim().isEmpty() || metric == null || metric.trim().isEmpty()
                || Double.isNaN(value) || Double.isInfinite(value)) return false;
        store.add(new BehaviorObservation(playerId, metric, value, System.currentTimeMillis(), ++sequence));
        revision++;
        return true;
    }

    /** Retains the original exact-key behavior and returns an immutable defensive copy. */
    public synchronized List<Double> getObservations(String playerId, String metric) {
        List<Double> result = new ArrayList<Double>();
        for (BehaviorObservation observation : store.getAll()) {
            if (same(playerId, observation.getPlayerId()) && same(metric, observation.getMetric())) {
                result.add(Double.valueOf(observation.getValue()));
            }
        }
        return Collections.unmodifiableList(result);
    }

    public synchronized BehaviorBaselineSnapshot snapshot() {
        Map<String, List<BehaviorObservation>> grouped = new LinkedHashMap<String, List<BehaviorObservation>>();
        for (BehaviorObservation observation : store.getAll()) {
            String key = observation.getPlayerId().length() + ":" + observation.getPlayerId() + observation.getMetric();
            List<BehaviorObservation> values = grouped.get(key);
            if (values == null) { values = new ArrayList<BehaviorObservation>(); grouped.put(key, values); }
            values.add(observation);
        }
        List<BehaviorMetricSeries> series = new ArrayList<BehaviorMetricSeries>();
        for (List<BehaviorObservation> values : grouped.values()) {
            BehaviorObservation first=values.get(0);
            series.add(new BehaviorMetricSeries(first.getPlayerId(), first.getMetric(), values));
        }
        return new BehaviorBaselineSnapshot(series, revision, System.currentTimeMillis());
    }

    public synchronized List<BehaviorMetricSeries> query(BehaviorBaselineQuery query) {
        List<BehaviorMetricSeries> result=new ArrayList<BehaviorMetricSeries>();
        for (BehaviorMetricSeries series : snapshot().getSeries()) {
            if (query == null || query.matches(series)) result.add(series);
        }
        return Collections.unmodifiableList(result);
    }

    public synchronized BehaviorBaselineStatistics statistics(String playerId, String metric) {
        return calculator.calculate(getObservations(playerId, metric));
    }

    public synchronized BehaviorBaselineComparison compare(String playerId, String metric, double currentValue) {
        if (Double.isNaN(currentValue) || Double.isInfinite(currentValue)) return null;
        BehaviorBaselineStatistics stats=statistics(playerId, metric);
        if (stats == null) return null;
        double deviation=stats.getStandardDeviation();
        return new BehaviorBaselineComparison(currentValue, stats.getMean(), currentValue-stats.getMean(),
                deviation == 0.0 ? 0.0 : (currentValue-stats.getMean())/deviation, deviation > 0.0);
    }

    public synchronized void clear() { store.clear(); revision++; }
    public synchronized long getRevision() { return revision; }
    private static boolean same(String a, String b) { return a == null ? b == null : a.equals(b); }
}
