package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionHistoryQuery {
    private final String actor, block;
    private final InteractionDecision decision;
    private final InteractionAction action;
    public InteractionHistoryQuery(String a, String b, InteractionDecision d, InteractionAction x) {
        actor=a;
        block=b;
        decision=d;
        action=x;
    }
    public java.util.List<InteractionAuditEntry> apply(java.util.List<InteractionAuditEntry> source) {
        java.util.List<InteractionAuditEntry> out=new java.util.ArrayList<InteractionAuditEntry>();
        for(InteractionAuditEntry e:source)if((actor==null||actor.equals(e.getActorId()))&&(block==null||block.equals(e.getBlockId()))&&(decision==null||decision==e.getDecision())&&(action==null||action==e.getAction()))out.add(e);
        return java.util.Collections.unmodifiableList(out);
    }
}
