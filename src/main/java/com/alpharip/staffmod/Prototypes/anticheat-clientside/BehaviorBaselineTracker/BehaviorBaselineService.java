package com.alpharip.staffmod.Prototypes.BehaviorBaselineTracker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Coordinates collection, snapshots, filtering, and descriptive baseline calculations. */
public final class BehaviorBaselineService {
    private final BehaviorBaselineStore store;
    private final BehaviorBaselineCalculator calculator = new BehaviorBaselineCalculator();
    private long revision;
    private long sequence;

    public BehaviorBaselineService() {
        this(new InMemoryBehaviorBaselineStore());
    }

    public BehaviorBaselineService(BehaviorBaselineStore store) {
        if (store == null) {
            throw new IllegalArgumentException("store is required");
        }
        this.store = store;
        for (BehaviorObservation observation : store.getAll()) {
            if (observation != null) {
                sequence = Math.max(sequence, observation.getSequence());
            }
        }
    }

    public synchronized boolean record(String playerId, String metric, double value) {
        if (blank(playerId) || blank(metric)
                || Double.isNaN(value) || Double.isInfinite(value)
                || sequence == Long.MAX_VALUE) {
            return false;
        }

        store.add(new BehaviorObservation(
                playerId.trim(),
                metric.trim(),
                value,
                System.currentTimeMillis(),
                sequence + 1L));
        sequence++;
        revision++;
        return true;
    }

    /** Retains exact-key lookup behavior and returns an immutable defensive copy. */
    public synchronized List<Double> getObservations(String playerId, String metric) {
        List<Double> result = new ArrayList<Double>();
        for (BehaviorObservation observation : store.getAll()) {
            if (same(playerId, observation.getPlayerId())
                    && same(metric, observation.getMetric())) {
                result.add(Double.valueOf(observation.getValue()));
            }
        }
        return Collections.unmodifiableList(result);
    }

    public synchronized BehaviorBaselineSnapshot snapshot() {
        Map<String, List<BehaviorObservation>> grouped =
                new LinkedHashMap<String, List<BehaviorObservation>>();
        for (BehaviorObservation observation : store.getAll()) {
            String key = observation.getPlayerId().length()
                    + ":" + observation.getPlayerId()
                    + observation.getMetric().length()
                    + ":" + observation.getMetric();
            List<BehaviorObservation> values = grouped.get(key);
            if (values == null) {
                values = new ArrayList<BehaviorObservation>();
                grouped.put(key, values);
            }
            values.add(observation);
        }

        List<BehaviorMetricSeries> series = new ArrayList<BehaviorMetricSeries>();
        for (List<BehaviorObservation> values : grouped.values()) {
            BehaviorObservation first = values.get(0);
            series.add(new BehaviorMetricSeries(
                    first.getPlayerId(),
                    first.getMetric(),
                    values));
        }
        return new BehaviorBaselineSnapshot(series, revision, System.currentTimeMillis());
    }

    public synchronized List<BehaviorMetricSeries> query(BehaviorBaselineQuery query) {
        List<BehaviorMetricSeries> result = new ArrayList<BehaviorMetricSeries>();
        for (BehaviorMetricSeries series : snapshot().getSeries()) {
            if (query == null || query.matches(series)) {
                result.add(series);
            }
        }
        return Collections.unmodifiableList(result);
    }

    public synchronized BehaviorBaselineStatistics statistics(String playerId, String metric) {
        return calculator.calculate(getObservations(playerId, metric));
    }

    public synchronized BehaviorBaselineComparison compare(
            String playerId,
            String metric,
            double currentValue) {
        if (Double.isNaN(currentValue) || Double.isInfinite(currentValue)) {
            return null;
        }
        BehaviorBaselineStatistics statistics = statistics(playerId, metric);
        if (statistics == null) {
            return null;
        }

        double deviation = statistics.getStandardDeviation();
        double distance = deviation == 0.0D
                ? 0.0D
                : (currentValue - statistics.getMean()) / deviation;
        return new BehaviorBaselineComparison(
                currentValue,
                statistics.getMean(),
                currentValue - statistics.getMean(),
                distance,
                deviation > 0.0D);
    }

    public synchronized void clear() {
        store.clear();
        revision++;
    }

    public synchronized long getRevision() {
        return revision;
    }

    private boolean blank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private static boolean same(String first, String second) {
        return first == null ? second == null : first.equals(second);
    }
}
