package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropHistoryQuery {
    private final String actor, item;
    private final DropDecision decision;
    private final DropAction action;
    public DropHistoryQuery(String a, String i, DropDecision d, DropAction x) {
        actor=a;
        item=i;
        decision=d;
        action=x;
    }
    public java.util.List<DropAuditEntry> apply(java.util.List<DropAuditEntry> src) {
        java.util.List<DropAuditEntry> out=new java.util.ArrayList<DropAuditEntry>();
        for(DropAuditEntry e:src)if((actor==null||actor.equals(e.getActorId()))&&(item==null||item.equals(e.getItemId()))&&(decision==null||decision==e.getDecision())&&(action==null||action==e.getAction()))out.add(e);
        return java.util.Collections.unmodifiableList(out);
    }
}
