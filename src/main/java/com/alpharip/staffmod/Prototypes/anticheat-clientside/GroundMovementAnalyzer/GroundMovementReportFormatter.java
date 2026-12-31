package com.alpharip.staffmod.prototypes.anticheatclientside.groundmovementanalyzer;

/** Formats descriptive sample results without assigning a movement or cheat verdict. */
public final class GroundMovementReportFormatter {
    public String format(GroundMovementAnalysisResult result) {
        if (result == null) return "Ground-movement review: no result supplied.";
        GroundMovementValidation validation = result.getValidation();
        StringBuilder report = new StringBuilder("Ground-movement observation review\n");
        if (validation == null || !validation.isValid()) {
            report.append("Status: INVALID\n");
            if (validation != null) {
                for (String issue : validation.getIssues()) {
                    report.append("- ").append(issue).append('\n');
                }
            }
            return report.toString();
        }

        GroundMovementStatistics stats = result.getStatistics();
        report.append("Status: VALID REVIEW DATA\n");
        report.append("Observation count: ").append(stats.getObservationCount()).append('\n');
        report.append("Negative values: ").append(stats.getNegativeCount()).append('\n');
        report.append("Zero values: ").append(stats.getZeroCount()).append('\n');
        report.append("Positive values: ").append(stats.getPositiveCount()).append('\n');
        if (stats.getObservationCount() > 0) {
            report.append("Minimum: ").append(stats.getMinimum()).append('\n');
            report.append("Maximum: ").append(stats.getMaximum()).append('\n');
            report.append("Average: ").append(stats.getAverage()).append('\n');
            report.append("Median: ").append(stats.getMedian()).append('\n');
        } else {
            report.append("Numeric statistics: unavailable (no observations).\n");
        }
        report.append("Note: numeric observations alone do not establish ground contact or prove cheating.");
        return report.toString();
    }
}
