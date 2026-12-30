package com.alpharip.staffmod.prototypes.anticheatclientside.firsthitreactiontime;

/** Formats observation state without assigning a cheat label or enforcement outcome. */
public final class FirstHitReactionTimeReportFormatter {
    public String format(FirstHitReactionTimeResult result) {
        if (result == null) return "First-hit reaction review: no result supplied.";
        FirstHitReactionTimeValidation validation = result.getValidation();
        StringBuilder report = new StringBuilder("First-hit reaction-time review\n");
        if (validation == null || !validation.isValid()) {
            report.append("Status: INVALID\n");
            if (validation != null) {
                for (String issue : validation.getIssues()) {
                    report.append("- ").append(issue).append('\n');
                }
            }
            return report.toString();
        }

        FirstHitReactionTimeStatistics stats = result.getStatistics();
        if (!stats.isObservationAvailable()) {
            report.append("Status: IDLE\nNo active observation is available.\n");
        } else if (!stats.isFirstHitAvailable()) {
            report.append("Status: PENDING\nAn observation is active; no first hit has been recorded.\n");
            report.append("Observation start (ms): ").append(stats.getObservationStartMillis()).append('\n');
        } else {
            report.append("Status: COMPLETE\n");
            report.append("Observation start (ms): ").append(stats.getObservationStartMillis()).append('\n');
            report.append("First-hit reaction time (ms): ").append(stats.getReactionTimeMillis()).append('\n');
        }
        report.append("Note: a single supplied reaction-time measurement is descriptive data, not proof of cheating.");
        return report.toString();
    }
}
