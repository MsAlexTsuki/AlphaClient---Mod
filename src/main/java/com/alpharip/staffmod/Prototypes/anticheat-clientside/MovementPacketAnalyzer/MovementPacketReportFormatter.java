package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPacketAnalyzer;

/** Human-readable report with explicit measurement and detection limitations. */
public final class MovementPacketReportFormatter {
    public String format(MovementPacketAnalysisResult result) {
        if (result == null) {
            return "Movement packet analysis: no result.";
        }
        StringBuilder report = new StringBuilder("Movement packet analysis\n");
        report.append("Validation: ")
                .append(result.getValidation() == null ? "unavailable"
                        : result.getValidation().isValid() ? "valid" : "invalid")
                .append('\n');
        if (result.getValidation() != null) {
            for (String issue : result.getValidation().getIssues()) {
                report.append("- ").append(issue).append('\n');
            }
        }
        if (!result.hasStatistics()) {
            return report.append("Statistics unavailable.\n").toString();
        }
        MovementPacketStatistics statistics = result.getStatistics();
        report.append("Samples: ").append(statistics.getSampleCount()).append('\n')
                .append("Valid transitions: ").append(statistics.getTransitionCount()).append('\n')
                .append("Invalid time intervals: ").append(statistics.getInvalidIntervalCount()).append('\n')
                .append("Non-finite transitions: ").append(statistics.getNonFiniteTransitionCount()).append('\n')
                .append("Total displacement: ").append(statistics.getTotalDistance()).append('\n')
                .append("Mean transition distance: ").append(statistics.getMeanDistance()).append('\n')
                .append("Maximum transition distance: ").append(statistics.getMaximumDistance()).append('\n')
                .append("Mean horizontal displacement: ").append(statistics.getMeanHorizontalDistance()).append('\n')
                .append("Mean speed per second: ").append(statistics.getMeanSpeedPerSecond()).append('\n')
                .append("Maximum speed per second: ").append(statistics.getMaximumSpeedPerSecond()).append('\n')
                .append("Metrics describe supplied coordinates only; they are not a cheat verdict. ")
                .append("Units, coordinate scale, capture timing and legitimate movement limits are unspecified.");
        return report.toString();
    }
}
