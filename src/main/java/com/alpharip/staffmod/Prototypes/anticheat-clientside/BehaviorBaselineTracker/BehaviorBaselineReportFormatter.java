package com.alpharip.staffmod.Prototypes.BehaviorBaselineTracker;

import java.util.Locale;

/** Formats snapshots and descriptive statistics as plain-text diagnostics. */
public final class BehaviorBaselineReportFormatter {
    public String format(BehaviorBaselineSnapshot snapshot) {
        if (snapshot == null) {
            return "Behavior baseline: unavailable";
        }

        StringBuilder report = new StringBuilder("Behavior baseline snapshot\n");
        report.append("Revision: ").append(snapshot.getRevision()).append('\n');
        report.append("Captured at (ms): ")
                .append(snapshot.getCapturedAtMillis()).append('\n');
        report.append("Series: ").append(snapshot.getSeries().size()).append('\n');

        for (BehaviorMetricSeries series : snapshot.getSeries()) {
            if (series == null) {
                continue;
            }
            report.append("- ")
                    .append(series.getPlayerId())
                    .append(" / ")
                    .append(series.getMetric())
                    .append(": ")
                    .append(series.size())
                    .append(" observations\n");
        }
        return report.toString();
    }

    public String format(BehaviorBaselineStatistics statistics) {
        if (statistics == null) {
            return "Statistics: unavailable";
        }

        return String.format(
                Locale.ROOT,
                "Count: %d%nMin: %.4f%nMax: %.4f%nMean: %.4f%nMedian: %.4f%nStdDev: %.4f",
                statistics.getCount(),
                statistics.getMinimum(),
                statistics.getMaximum(),
                statistics.getMean(),
                statistics.getMedian(),
                statistics.getStandardDeviation());
    }
}
