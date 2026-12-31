package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseHistoryQuery {
    private final String actor, item;
    private final UseDecision decision;
    private final UseAction action;
    public UseHistoryQuery(String a, String i, UseDecision d, UseAction x) {
        actor=a;
        item=i;
        decision=d;
        action=x;
    }
    public java.util.List<UseAuditEntry> apply(java.util.List<UseAuditEntry> es) {
        java.util.List<UseAuditEntry> out=new java.util.ArrayList<UseAuditEntry>();
        for(UseAuditEntry e:es)if((actor==null||actor.equals(e.getActor()))&&(item==null||item.equals(e.getItem()))&&(decision==null||decision==e.getDecision())&&(action==null||action==e.getAction()))out.add(e);
        return java.util.Collections.unmodifiableList(out);
    }
}
