package com.alpharip.staffmod.Prototypes.BehaviorClusterer;

/** Produces readable diagnostics without assigning meaning to behavior labels. */
public final class BehaviorClusterReportFormatter {
    public String format(BehaviorClusterSnapshot snapshot) {
        if (snapshot == null) {
            return "Behavior clusters: unavailable";
        }

        StringBuilder report = new StringBuilder("Behavior cluster snapshot\n");
        report.append("Revision: ").append(snapshot.getRevision()).append('\n');
        report.append("Captured at (ms): ")
                .append(snapshot.getCapturedAtMillis()).append('\n');
        report.append("Clusters: ").append(snapshot.getClusters().size()).append('\n');

        for (BehaviorCluster cluster : snapshot.getClusters()) {
            if (cluster == null) {
                continue;
            }
            report.append("- ")
                    .append(cluster.getName())
                    .append(" (")
                    .append(cluster.size())
                    .append(" labels)\n");
            for (BehaviorClusterEntry entry : cluster.getEntries()) {
                if (entry == null) {
                    continue;
                }
                report.append("  #")
                        .append(entry.getSequence())
                        .append(": ")
                        .append(entry.getLabel())
                        .append('\n');
            }
        }
        return report.toString();
    }
}
