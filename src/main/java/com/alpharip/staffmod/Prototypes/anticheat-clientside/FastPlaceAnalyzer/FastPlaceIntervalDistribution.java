package com.alpharip.staffmod.prototypes.anticheatclientside.fastplaceanalyzer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Sorted immutable view of adjacent placement intervals, in milliseconds. */
public final class FastPlaceIntervalDistribution {
    private final List<Long> intervalsMillis;

    public FastPlaceIntervalDistribution(List<Long> intervalsMillis) {
        List<Long> copy = intervalsMillis == null
                ? new ArrayList<Long>() : new ArrayList<Long>(intervalsMillis);
        Collections.sort(copy);
        this.intervalsMillis = Collections.unmodifiableList(copy);
    }

    public List<Long> getIntervalsMillis() { return intervalsMillis; }
    public int size() { return intervalsMillis.size(); }
    public long getAt(int index) { return intervalsMillis.get(index).longValue(); }

    public double getMedianMillis() {
        if (intervalsMillis.isEmpty()) return Double.NaN;
        int middle = intervalsMillis.size() / 2;
        if (intervalsMillis.size() % 2 == 1) return (double) getAt(middle);
        return ((double) getAt(middle - 1) + (double) getAt(middle)) / 2.0D;
    }

    /** Nearest-rank percentile; accepted range is (0, 1]. */
    public double getNearestRankPercentile(double percentile) {
        if (intervalsMillis.isEmpty() || Double.isNaN(percentile)
                || percentile <= 0.0D || percentile > 1.0D) return Double.NaN;
        int rank = (int) Math.ceil(percentile * intervalsMillis.size());
        return (double) getAt(Math.max(0, rank - 1));
    }
}
