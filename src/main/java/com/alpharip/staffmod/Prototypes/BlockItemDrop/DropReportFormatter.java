package com.alpharip.staffmod.prototypes.blockitemdrop;

/** Formats item-drop statistics and individual audit entries. */
public final class DropReportFormatter {
    public String format(DropStatistics statistics) {
        if (statistics == null) {
            return "Item drop report\nStatistics: unavailable";
        }

        StringBuilder report = new StringBuilder("Item drop report\n");
        report.append("Allowed: ").append(statistics.getAllowed()).append('\n');
        report.append("Denied: ").append(statistics.getDenied()).append('\n');
        report.append("By item: ").append(statistics.getByItem());
        return report.toString();
    }

    public String format(DropAuditEntry entry) {
        if (entry == null) {
            return "Drop audit entry: unavailable";
        }
        return entry.getTimestamp()
                + " | " + entry.getActorId()
                + " | " + entry.getItemId()
                + " x" + entry.getAmount()
                + " | " + entry.getDecision()
                + " | " + entry.getReason();
    }
}
