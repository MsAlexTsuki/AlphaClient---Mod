package com.alpharip.staffmod.Prototypes.BehaviorClusterer;

/** Produces readable diagnostics without assigning meaning to behavior labels. */
public final class BehaviorClusterReportFormatter {
    public String format(BehaviorClusterSnapshot snapshot) {
        if (snapshot == null) return "Behavior clusters: unavailable";
        StringBuilder out=new StringBuilder();
        out.append("Behavior cluster snapshot\n");
        out.append("Revision: ").append(snapshot.getRevision()).append('\n');
        out.append("Captured at (ms): ").append(snapshot.getCapturedAtMillis()).append('\n');
        out.append("Clusters: ").append(snapshot.getClusters().size()).append('\n');
        for (BehaviorCluster cluster : snapshot.getClusters()) {
            out.append("- ").append(cluster.getName()).append(" (").append(cluster.size()).append(" labels)\n");
            for (BehaviorClusterEntry entry : cluster.getEntries())
                out.append("  #").append(entry.getSequence()).append(": ").append(entry.getLabel()).append('\n');
        }
        return out.toString();
    }
}
