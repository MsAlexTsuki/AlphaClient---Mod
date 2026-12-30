package com.alpharip.staffmod.prototypes.anticheatclientside.hitaccuracypercentage;

/** Formats descriptive hit-accuracy output without treating it as cheat evidence. */
public final class HitAccuracyReportFormatter {
    public String format(HitAccuracyAnalysisResult result) {
        if (result == null) {
            return "Hit-accuracy review: no result supplied.";
        }

        HitAccuracyValidation validation = result.getValidation();
        StringBuilder report = new StringBuilder("Hit-accuracy review\n");
        if (validation == null || !validation.isValid()) {
            report.append("Status: INVALID\n");
            if (validation != null) {
                for (String issue : validation.getIssues()) {
                    report.append("- ").append(issue).append('\n');
                }
            }
            return report.toString();
        }

        HitAccuracyStatistics stats = result.getStatistics();
        report.append("Status: VALID REVIEW DATA\n");
        report.append("Attempts: ").append(stats.getAttempts()).append('\n');
        report.append("Successful hits: ").append(stats.getHits()).append('\n');
        report.append("Misses: ").append(stats.getMisses()).append('\n');
        report.append("Hit accuracy: ").append(stats.getAccuracyPercent()).append("%\n");
        report.append("Note: this percentage describes supplied attempt outcomes only; "
                + "it does not establish aim quality, combat legitimacy, or cheating.");
        return report.toString();
    }
}
