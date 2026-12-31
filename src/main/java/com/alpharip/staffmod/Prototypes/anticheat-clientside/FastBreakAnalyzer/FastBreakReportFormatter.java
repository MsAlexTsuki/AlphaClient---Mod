package com.alpharip.staffmod.prototypes.anticheatclientside.fastbreakanalyzer;

/** Formats descriptive break-duration statistics without cheat labels or verdicts. */
public final class FastBreakReportFormatter {
    public String format(FastBreakResult result) {
        if (result == null) return "Fast-break review: no result supplied.";
        StringBuilder report = new StringBuilder("Block-break duration review\n");
        if (result.getValidation() == null || !result.getValidation().isValid()) {
            report.append("Status: INVALID\n");
            if (result.getValidation() != null) {
                for (String issue : result.getValidation().getIssues()) {
                    report.append("- ").append(issue).append('\n');
                }
            }
            return report.toString();
        }

        FastBreakStatistics stats = result.getStatistics();
        report.append("Status: VALID\n");
        report.append("Samples: ").append(stats.getSampleCount()).append('\n');
        if (stats.getSampleCount() == 0) {
            report.append("No duration samples have been recorded.\n");
        } else {
            report.append("Zero-duration samples: ").append(stats.getZeroDurationCount()).append('\n');
            report.append("Shortest (ms): ").append(stats.getShortestMillis()).append('\n');
            report.append("Longest (ms): ").append(stats.getLongestMillis()).append('\n');
            report.append("Mean (ms): ").append(stats.getMeanMillis()).append('\n');
            report.append("Median (ms): ").append(stats.getMedianMillis()).append('\n');
            report.append("95th percentile (ms): ").append(stats.getPercentile95Millis()).append('\n');
            report.append("Population standard deviation (ms): ")
                    .append(stats.getPopulationStandardDeviationMillis()).append('\n');
        }
        report.append("Note: these are caller-supplied duration statistics, not proof of fast-break cheating.");
        return report.toString();
    }
}
