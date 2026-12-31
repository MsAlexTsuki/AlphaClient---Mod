package com.alpharip.staffmod.prototypes.anticheatclientside.flyanalyzer;

/** Formats descriptive movement metrics without declaring a player to be cheating. */
public final class FlyReportFormatter {
    public String format(FlyAnalysisResult result) {
        if (result == null) return "Flight observation review: no result supplied.";
        FlyValidation validation = result.getValidation();
        StringBuilder report = new StringBuilder("Flight observation review\n");
        if (validation == null || !validation.isValid()) {
            report.append("Status: INVALID\n");
            if (validation != null) {
                for (String issue : validation.getIssues()) {
                    report.append("- ").append(issue).append('\n');
                }
            }
            return report.toString();
        }

        FlyMovementStatistics stats = result.getStatistics();
        report.append("Status: VALID REVIEW DATA\n");
        report.append("Observations: ").append(stats.getObservationCount()).append('\n');
        report.append("Grounded observations: ").append(stats.getGroundedCount()).append('\n');
        report.append("Airborne observations: ").append(stats.getAirborneCount()).append('\n');
        report.append("Finite vertical deltas: ").append(stats.getFiniteDeltaCount()).append('\n');
        report.append("Non-finite vertical deltas: ").append(stats.getNonFiniteDeltaCount()).append('\n');
        report.append("Timestamp pairs in descending order: ")
                .append(stats.getDescendingTimestampPairCount()).append('\n');
        if (stats.hasFiniteDeltaStatistics()) {
            report.append("Minimum vertical delta: ").append(stats.getMinimumVerticalDelta()).append('\n');
            report.append("Maximum vertical delta: ").append(stats.getMaximumVerticalDelta()).append('\n');
            report.append("Mean vertical delta: ").append(stats.getMeanVerticalDelta()).append('\n');
        } else {
            report.append("Vertical-delta statistics: unavailable (no finite values).\n");
        }
        report.append("Note: these supplied observations and descriptive metrics are not proof of flight cheating.");
        return report.toString();
    }
}
