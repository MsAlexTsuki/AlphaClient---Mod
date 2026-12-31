package com.alpharip.staffmod.prototypes.anticheatclientside.fastbreakanalyzer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Stores caller-supplied block-break durations for later review.
 * This class does not observe Minecraft events or decide whether breaking is legitimate.
 */
public class FastBreakAnalyzer {
    private final List<Long> breakDurationsMillis = new ArrayList<Long>();

    public synchronized void recordBreakDuration(long durationMillis) {
        if (durationMillis >= 0L) breakDurationsMillis.add(Long.valueOf(durationMillis));
    }

    public synchronized List<Long> getBreakDurationsMillis() {
        return Collections.unmodifiableList(new ArrayList<Long>(breakDurationsMillis));
    }

    public synchronized long getShortestBreakDurationMillis() {
        if (breakDurationsMillis.isEmpty()) return -1L;
        long shortest = Long.MAX_VALUE;
        for (Long duration : breakDurationsMillis) shortest = Math.min(shortest, duration.longValue());
        return shortest;
    }

    public synchronized void clear() { breakDurationsMillis.clear(); }

    /** Returns an immutable point-in-time copy of the currently recorded durations. */
    public synchronized FastBreakSnapshot snapshot() {
        return new FastBreakSnapshot(breakDurationsMillis);
    }

    /** Reviews the current samples without changing them or applying cheat thresholds. */
    public synchronized FastBreakResult analyze(FastBreakAnalysisSettings settings) {
        return new FastBreakAnalysisService().analyze(snapshot(), settings);
    }
}
