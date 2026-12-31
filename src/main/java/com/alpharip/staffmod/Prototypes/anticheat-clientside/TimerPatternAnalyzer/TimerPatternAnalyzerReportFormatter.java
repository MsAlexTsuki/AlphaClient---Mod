package com.alpharip.staffmod.staffops.ideas;

/** Formats a plain-text diagnostic summary without making an automatic cheat determination. */
public final class TimerPatternAnalyzerReportFormatter {
    public String format(TimerPatternAnalyzerSnapshot snapshot) {
        if (snapshot == null) {
            return "TimerPatternAnalyzer: no snapshot.";
        }

        StringBuilder report = new StringBuilder();
        report.append("TimerPatternAnalyzer summary").append('\n');
        report.append("Records: ").append(snapshot.getCount()).append('\n');
        report.append("Captured at (ms): ").append(snapshot.getCapturedAtMillis()).append('\n');
        report.append("Caller-supplied data only.");
        return report.toString();
    }
}
