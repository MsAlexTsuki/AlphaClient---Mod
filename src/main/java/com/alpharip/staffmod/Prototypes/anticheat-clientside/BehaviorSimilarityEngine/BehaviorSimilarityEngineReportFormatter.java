package com.alpharip.staffmod.staffops.ideas;

/** Formats a plain-text diagnostic summary without making an automatic cheat determination. */
public final class BehaviorSimilarityEngineReportFormatter {
    public String format(BehaviorSimilarityEngineSnapshot snapshot) {
        if (snapshot == null) {
            return "BehaviorSimilarityEngine: no snapshot.";
        }

        StringBuilder report = new StringBuilder();
        report.append("BehaviorSimilarityEngine review summary").append('\n');
        report.append("Samples: ").append(snapshot.getSampleCount()).append('\n');
        report.append("Captured at (ms): ").append(snapshot.getCapturedAtMillis()).append('\n');
        report.append("Manual review required; no verdict generated.");
        return report.toString();
    }
}
