package com.alpharip.staffmod.Prototypes.BehaviorBaselineTracker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable point-in-time view of all collected behavior series. */
public final class BehaviorBaselineSnapshot {
    private final List<BehaviorMetricSeries> series;
    private final long revision;
    private final long capturedAtMillis;

    public BehaviorBaselineSnapshot(
            List<BehaviorMetricSeries> series,
            long revision,
            long capturedAtMillis) {
        if (series == null || revision < 0L || capturedAtMillis < 0L) {
            throw new IllegalArgumentException("Valid series, revision and capture time are required.");
        }
        this.series = Collections.unmodifiableList(
                new ArrayList<BehaviorMetricSeries>(series));
        this.revision = revision;
        this.capturedAtMillis = capturedAtMillis;
    }

    public List<BehaviorMetricSeries> getSeries() { return series; }
    public long getRevision() { return revision; }
    public long getCapturedAtMillis() { return capturedAtMillis; }

    public BehaviorMetricSeries find(String playerId, String metric) {
        for (BehaviorMetricSeries item : series) {
            if (item.getPlayerId().equals(playerId) && item.getMetric().equals(metric)) {
                return item;
            }
        }
        return null;
    }
}
