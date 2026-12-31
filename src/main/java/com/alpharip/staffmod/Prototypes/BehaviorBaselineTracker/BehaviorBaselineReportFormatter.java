package com.alpharip.staffmod.Prototypes.BehaviorBaselineTracker;

import java.util.Locale;

/** Formats snapshots and statistics as plain text for diagnostics. */
public final class BehaviorBaselineReportFormatter {
    public String format(BehaviorBaselineSnapshot snapshot) {
        if (snapshot == null) return "Behavior baseline: unavailable";
        StringBuilder out=new StringBuilder();
        out.append("Behavior baseline snapshot\n");
        out.append("Revision: ").append(snapshot.getRevision()).append('\n');
        out.append("Captured at (ms): ").append(snapshot.getCapturedAtMillis()).append('\n');
        out.append("Series: ").append(snapshot.getSeries().size()).append('\n');
        for (BehaviorMetricSeries series : snapshot.getSeries()) {
            out.append("- ").append(series.getPlayerId()).append(" / ").append(series.getMetric())
                    .append(": ").append(series.size()).append(" observations\n");
        }
        return out.toString();
    }
    public String format(BehaviorBaselineStatistics statistics) {
        if (statistics == null) return "Statistics: unavailable";
        return String.format(Locale.ROOT,
                "Count: %d%nMin: %.4f%nMax: %.4f%nMean: %.4f%nMedian: %.4f%nStdDev: %.4f",
                statistics.getCount(), statistics.getMinimum(), statistics.getMaximum(),
                statistics.getMean(), statistics.getMedian(), statistics.getStandardDeviation());
    }
}
