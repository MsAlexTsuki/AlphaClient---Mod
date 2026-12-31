package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionStatistics {
    private final long allowed, denied;
    private final java.util.Map<InteractionAction, Long> byAction;
    public InteractionStatistics(java.util.List<InteractionAuditEntry> entries) {
        long a=0, d=0;
        java.util.Map<InteractionAction, Long> m=new java.util.EnumMap<InteractionAction, Long>(InteractionAction.class);
        for(InteractionAuditEntry e:entries) {
            if(e.getDecision()==InteractionDecision.ALLOW)a++;
            else d++;
            Long n=m.get(e.getAction());
            m.put(e.getAction(), n==null?1:n+1);
        }
        allowed=a;
        denied=d;
        byAction=java.util.Collections.unmodifiableMap(m);
    }
    public long getAllowed() {
        return allowed;
    }
    public long getDenied() {
        return denied;
    }
    public java.util.Map<InteractionAction, Long> getByAction() {
        return byAction;
    }
}
