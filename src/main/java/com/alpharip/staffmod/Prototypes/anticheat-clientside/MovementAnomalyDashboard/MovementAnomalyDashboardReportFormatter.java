package com.alpharip.staffmod.staffops.ideas;

/** Formats a plain-text diagnostic summary without making an automatic cheat determination. */
public final class MovementAnomalyDashboardReportFormatter {
    public String format(MovementAnomalyDashboardSnapshot snapshot) {
        if (snapshot == null) {
            return "MovementAnomalyDashboard: no snapshot.";
        }

        StringBuilder report = new StringBuilder();
        report.append("MovementAnomalyDashboard monitoring summary").append('\n');
        report.append("Enabled: ").append(snapshot.isEnabled()).append('\n');
        report.append("Entries: ").append(snapshot.getEntryCount()).append('\n');
        report.append("Captured at (ms): ").append(snapshot.getCapturedAtMillis()).append('\n');
        report.append("No detection verdict is produced.");
        return report.toString();
    }
}
