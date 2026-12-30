package com.alpharip.staffmod.prototypes.anticheatclientside.fastbreakanalyzer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Sorted immutable duration distribution used by the statistics analyzer. */
public final class FastBreakDistribution {
    private final List<Long> sortedDurationsMillis;

    public FastBreakDistribution(List<Long> durationsMillis) {
        List<Long> copy = durationsMillis == null
                ? new ArrayList<Long>() : new ArrayList<Long>(durationsMillis);
        Collections.sort(copy);
        this.sortedDurationsMillis = Collections.unmodifiableList(copy);
    }

    public List<Long> getSortedDurationsMillis() { return sortedDurationsMillis; }
    public int size() { return sortedDurationsMillis.size(); }

    public long getAt(int index) { return sortedDurationsMillis.get(index).longValue(); }

    public double getMedianMillis() {
        if (sortedDurationsMillis.isEmpty()) return Double.NaN;
        int middle = sortedDurationsMillis.size() / 2;
        if (sortedDurationsMillis.size() % 2 == 1) return getAt(middle);
        return ((double) getAt(middle - 1) + (double) getAt(middle)) / 2.0D;
    }

    /** Nearest-rank percentile, where percentile is in the inclusive range (0, 1]. */
    public double getNearestRankPercentile(double percentile) {
        if (sortedDurationsMillis.isEmpty() || Double.isNaN(percentile)
                || percentile <= 0.0D || percentile > 1.0D) return Double.NaN;
        int rank = (int) Math.ceil(percentile * sortedDurationsMillis.size());
        return getAt(Math.max(0, rank - 1));
    }
}
