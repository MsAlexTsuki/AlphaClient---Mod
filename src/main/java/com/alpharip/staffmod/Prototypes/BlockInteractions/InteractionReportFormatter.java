package com.alpharip.staffmod.prototypes.blockinteractions;

/** Formats interaction statistics and individual audit entries. */
public final class InteractionReportFormatter {
    public String format(InteractionStatistics statistics) {
        if (statistics == null) {
            return "Block interaction report\nStatistics: unavailable";
        }

        StringBuilder report = new StringBuilder("Block interaction report\n");
        report.append("Allowed: ").append(statistics.getAllowed()).append('\n');
        report.append("Denied: ").append(statistics.getDenied()).append('\n');
        report.append("By action: ").append(statistics.getByAction());
        return report.toString();
    }

    public String format(InteractionAuditEntry entry) {
        if (entry == null) {
            return "Interaction audit entry: unavailable";
        }
        return entry.getTimestamp()
                + " | " + entry.getActorId()
                + " | " + entry.getAction()
                + " | " + entry.getBlockId()
                + " | " + entry.getDecision()
                + " | " + entry.getReason();
    }
}
