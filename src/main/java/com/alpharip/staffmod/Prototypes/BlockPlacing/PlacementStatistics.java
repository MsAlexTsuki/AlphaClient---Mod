package com.alpharip.staffmod.prototypes.blockplacing;
/** Aggregates ALLOW and DENY audit totals. */
public final class PlacementStatistics  {
    private final int allowed,denied;
    public PlacementStatistics(java.util.List<PlacementAuditEntry> entries) {
        int a=0,d=0;
        for(PlacementAuditEntry e:entries)if(e.getResult().getDecision()==PlacementDecision.ALLOW)a++;
        else d++;
        allowed=a;
        denied=d;

    }
    public int getAllowed() {
        return allowed;

    }
    public int getDenied() {
        return denied;

    }
    public int getTotal() {
        return allowed+denied;

    }

}
