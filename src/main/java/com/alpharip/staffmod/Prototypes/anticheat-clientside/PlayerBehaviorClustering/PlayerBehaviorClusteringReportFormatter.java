package com.alpharip.staffmod.staffops.ideas;

/** Formats a plain-text diagnostic summary without making an automatic cheat determination. */
public final class PlayerBehaviorClusteringReportFormatter {
    public String format(PlayerBehaviorClusteringSnapshot snapshot) {
        if (snapshot == null) {
            return "PlayerBehaviorClustering: no snapshot.";
        }

        StringBuilder report = new StringBuilder();
        report.append("PlayerBehaviorClustering summary").append('\n');
        report.append("Records: ").append(snapshot.getCount()).append('\n');
        report.append("Captured at (ms): ").append(snapshot.getCapturedAtMillis()).append('\n');
        report.append("Caller-supplied data only.");
        return report.toString();
    }
}
