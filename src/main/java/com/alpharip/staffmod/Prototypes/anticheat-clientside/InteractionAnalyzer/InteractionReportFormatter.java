package com.alpharip.staffmod.staffops.ideas;

import java.util.Map;

/** Formats descriptive analysis output for logs or investigation notes. */
public final class InteractionReportFormatter {
    public String format(InteractionAnalysisResult result) {
        StringBuilder report = new StringBuilder();
        report.append("Interaction analysis").append('\n');
        if (result == null) {
            return report.append("Status: invalid").append('\n')
                    .append("Reason: analysis result is missing.").toString();
        }

        if (!result.isValid()) {
            report.append("Status: invalid").append('\n');
            for (String issue : result.getValidation().getIssues()) {
                report.append("- ").append(issue).append('\n');
            }
            return report.toString();
        }

        InteractionStatistics stats = result.getStatistics();
        report.append("Status: valid").append('\n');
        report.append("Interactions: ").append(stats.getInteractionCount()).append('\n');
        report.append("Blank actor fields: ").append(stats.getBlankActorCount()).append('\n');
        report.append("Blank target fields: ").append(stats.getBlankTargetCount()).append('\n');
        report.append("Blank kind fields: ").append(stats.getBlankKindCount()).append('\n');
        report.append("Adjacent timestamp regressions: ")
                .append(stats.getTimestampRegressionCount()).append('\n');
        if (stats.hasTimestampRange()) {
            report.append("Earliest timestamp (ms): ")
                    .append(stats.getEarliestTimestampMillis()).append('\n');
            report.append("Latest timestamp (ms): ")
                    .append(stats.getLatestTimestampMillis()).append('\n');
        } else {
            report.append("Timestamp range: unavailable (no events)").append('\n');
        }
        appendCounts(report, "Actors", stats.getActorCounts());
        appendCounts(report, "Targets", stats.getTargetCounts());
        appendCounts(report, "Kinds", stats.getKindCounts());
        report.append("Note: caller-supplied records are descriptive data, not proof ")
                .append("of a specific action, automation, or cheating.");
        return report.toString();
    }

    private static void appendCounts(StringBuilder report, String label,
            Map<String, Integer> counts) {
        report.append(label).append(':').append('\n');
        if (counts.isEmpty()) {
            report.append("- none").append('\n');
            return;
        }
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            report.append("- [").append(entry.getKey()).append("]: ")
                    .append(entry.getValue()).append('\n');
        }
    }
}
