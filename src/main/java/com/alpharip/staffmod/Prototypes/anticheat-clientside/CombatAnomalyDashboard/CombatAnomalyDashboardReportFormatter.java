package com.alpharip.staffmod.staffops.ideas;
/** Readable summary; does not create an automatic cheat verdict. */
public final class CombatAnomalyDashboardReportFormatter {
    public String format(CombatAnomalyDashboardSnapshot s) {
        if(s==null)return "CombatAnomalyDashboard: no snapshot.";
        return "CombatAnomalyDashboard summary\nEntries: "+s.getCount()+"\nCaptured: "+s.getCapturedAtMillis()+"\nCaller-supplied data only.";
    }
}
