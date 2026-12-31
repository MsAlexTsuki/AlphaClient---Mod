package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseReportFormatter {
    public String format(UseStatistics s) {
        return "Item use report\nAllowed: "+s.getAllowed()+"\nDenied: "+s.getDenied()+"\nBy item: "+s.getItems()+"\nBy action: "+s.getActions();
    }
    public String format(UseAuditEntry e) {
        return e.getTime()+" | "+e.getActor()+" | "+e.getItem()+" | "+e.getAction()+" | "+e.getDecision()+" | "+e.getReason();
    }
}
