package com.alpharip.staffmod.staffops.ideas;
/** Plain-text monitoring summary; no automatic cheat verdict. */
public final class MovementAnomalyDashboardReportFormatter {
    public String format(MovementAnomalyDashboardSnapshot s) {
        if(s==null)return "MovementAnomalyDashboard: no snapshot.";
        return "MovementAnomalyDashboard monitoring summary\nEnabled: "+s.isEnabled()+"\nEntries: "+s.getEntryCount()+"\nCaptured: "+s.getCapturedAtMillis()+"\nNo detection verdict is produced.";
    }
}
