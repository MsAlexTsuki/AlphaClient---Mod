package com.alpharip.staffmod.staffops.ideas;

/** Formats a plain-text diagnostic summary without making an automatic cheat determination. */
public final class BehaviorPatternLibraryReportFormatter {
    public String format(BehaviorPatternLibrarySnapshot snapshot) {
        if (snapshot == null) {
            return "BehaviorPatternLibrary: no snapshot.";
        }

        StringBuilder report = new StringBuilder();
        report.append("BehaviorPatternLibrary diagnostic summary").append('\n');
        report.append("Items: ").append(snapshot.getCount()).append('\n');
        report.append("Captured at (ms): ").append(snapshot.getCapturedAtMillis()).append('\n');
        report.append("No cheat verdict is produced.");
        return report.toString();
    }
}
