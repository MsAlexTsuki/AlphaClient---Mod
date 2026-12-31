package com.alpharip.staffmod.prototypes.blockitemuse;

/** Formats item-use statistics and individual audit entries for review. */
public final class UseReportFormatter {
    public String format(UseStatistics statistics) {
        if (statistics == null) {
            return "Item use report\nStatistics: unavailable";
        }

        StringBuilder report = new StringBuilder("Item use report\n");
        report.append("Allowed: ").append(statistics.getAllowed()).append('\n');
        report.append("Denied: ").append(statistics.getDenied()).append('\n');
        report.append("By item: ").append(statistics.getItems()).append('\n');
        report.append("By action: ").append(statistics.getActions());
        return report.toString();
    }

    public String format(UseAuditEntry entry) {
        if (entry == null) {
            return "Item-use audit entry: unavailable";
        }
        return entry.getTime()
                + " | " + entry.getActor()
                + " | " + entry.getItem()
                + " | " + entry.getAction()
                + " | " + entry.getDecision()
                + " | " + entry.getReason();
    }
}
