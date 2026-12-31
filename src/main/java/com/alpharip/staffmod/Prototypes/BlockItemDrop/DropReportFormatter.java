package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropReportFormatter {
    public String format(DropStatistics s) {
        return "Item drop report\nAllowed: "+s.getAllowed()+"\nDenied: "+s.getDenied()+"\nBy item: "+s.getByItem();
    }
    public String format(DropAuditEntry e) {
        return e.getTimestamp()+" | "+e.getActorId()+" | "+e.getItemId()+" x"+e.getAmount()+" | "+e.getDecision()+" | "+e.getReason();
    }
}
