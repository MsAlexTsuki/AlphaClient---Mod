package com.alpharip.staffmod.staffops.ideas;
/** Plain-text monitoring summary; no automatic cheat verdict. */
public final class PacketAnomalyDashboardReportFormatter {
    public String format(PacketAnomalyDashboardSnapshot s) {
        if(s==null)return "PacketAnomalyDashboard: no snapshot.";
        return "PacketAnomalyDashboard monitoring summary\nEnabled: "+s.isEnabled()+"\nEntries: "+s.getEntryCount()+"\nCaptured: "+s.getCapturedAtMillis()+"\nNo detection verdict is produced.";
    }
}
