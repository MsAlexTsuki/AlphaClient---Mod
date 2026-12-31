package com.alpharip.staffmod.prototypes.anticheatclientside.fastplaceanalyzer;

/** Formats interval statistics without assigning a cheat label or enforcement outcome. */
public final class FastPlaceReportFormatter {
    public String format(FastPlaceResult result) {
        if (result == null) return "Fast-place review: no result supplied.";
        StringBuilder report = new StringBuilder("Block-placement interval review\n");
        FastPlaceValidation validation = result.getValidation();
        if (validation == null || !validation.isValid()) {
            report.append("Status: INVALID\n");
            if (validation != null) {
                for (String issue : validation.getIssues()) {
                    report.append("- ").append(issue).append('\n');
                }
            }
            return report.toString();
        }

        FastPlaceStatistics stats = result.getStatistics();
        report.append("Status: VALID\n");
        report.append("Timestamps: ").append(stats.getTimestampCount()).append('\n');
        report.append("Intervals: ").append(stats.getIntervalCount()).append('\n');
        if (stats.getIntervalCount() == 0) {
            report.append("At least two timestamps are required to calculate an interval.\n");
        } else {
            report.append("Negative intervals: ").append(stats.getNegativeIntervalCount()).append('\n');
            report.append("Zero intervals: ").append(stats.getZeroIntervalCount()).append('\n');
            report.append("Shortest interval (ms): ").append(stats.getShortestIntervalMillis()).append('\n');
            report.append("Longest interval (ms): ").append(stats.getLongestIntervalMillis()).append('\n');
            report.append("Mean interval (ms): ").append(stats.getMeanIntervalMillis()).append('\n');
            report.append("Median interval (ms): ").append(stats.getMedianIntervalMillis()).append('\n');
            report.append("95th percentile (ms): ").append(stats.getPercentile95Millis()).append('\n');
            report.append("Population standard deviation (ms): ")
                    .append(stats.getPopulationStandardDeviationMillis()).append('\n');
        }
        report.append("Note: supplied timestamps and derived intervals are descriptive data, not proof of fast-place cheating.");
        return report.toString();
    }
}
