package com.alpharip.staffmod.staffops.ideas;

/** Formats a plain-text diagnostic summary without making an automatic cheat determination. */
public final class CombatAnomalyDashboardReportFormatter {
    public String format(CombatAnomalyDashboardSnapshot snapshot) {
        if (snapshot == null) {
            return "CombatAnomalyDashboard: no snapshot.";
        }

        StringBuilder report = new StringBuilder();
        report.append("CombatAnomalyDashboard summary").append('\n');
        report.append("Entries: ").append(snapshot.getCount()).append('\n');
        report.append("Captured at (ms): ").append(snapshot.getCapturedAtMillis()).append('\n');
        report.append("Caller-supplied data only.");
        return report.toString();
    }
}
