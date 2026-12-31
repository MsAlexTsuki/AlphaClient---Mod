package com.alpharip.staffmod.staffops.ideas;

/** Formats a plain-text diagnostic summary without making an automatic cheat determination. */
public final class BehaviorSequenceEngineReportFormatter {
    public String format(BehaviorSequenceEngineSnapshot snapshot) {
        if (snapshot == null) {
            return "BehaviorSequenceEngine: no snapshot.";
        }

        StringBuilder report = new StringBuilder();
        report.append("BehaviorSequenceEngine diagnostic summary").append('\n');
        report.append("Items: ").append(snapshot.getCount()).append('\n');
        report.append("Captured at (ms): ").append(snapshot.getCapturedAtMillis()).append('\n');
        report.append("No cheat verdict is produced.");
        return report.toString();
    }
}
