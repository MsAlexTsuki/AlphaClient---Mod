package com.alpharip.staffmod.staffops.ideas;

/** Formats a plain-text diagnostic summary without making an automatic cheat determination. */
public final class TargetAcquisitionAnalyzerReportFormatter {
    public String format(TargetAcquisitionAnalyzerSnapshot snapshot) {
        if (snapshot == null) {
            return "TargetAcquisitionAnalyzer: no snapshot.";
        }

        StringBuilder report = new StringBuilder();
        report.append("TargetAcquisitionAnalyzer summary").append('\n');
        report.append("Entries: ").append(snapshot.getCount()).append('\n');
        report.append("Captured at (ms): ").append(snapshot.getCapturedAtMillis()).append('\n');
        report.append("Caller-supplied data only.");
        return report.toString();
    }
}
