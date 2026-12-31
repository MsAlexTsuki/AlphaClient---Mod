package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionReportFormatter {
    public String format(InteractionStatistics s) {
        return "Block interaction report\nAllowed: "+s.getAllowed()+"\nDenied: "+s.getDenied()+"\nBy action: "+s.getByAction();
    }
    public String format(InteractionAuditEntry e) {
        return e.getTimestamp()+" | "+e.getActorId()+" | "+e.getAction()+" | "+e.getBlockId()+" | "+e.getDecision()+" | "+e.getReason();
    }
}
