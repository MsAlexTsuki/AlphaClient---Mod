package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropStatistics {
    private final long allowed, denied;
    private final java.util.Map<String, Long> byItem;
    public DropStatistics(java.util.List<DropAuditEntry> es) {
        long a=0, d=0;
        java.util.Map<String, Long> m=new java.util.LinkedHashMap<String, Long>();
        for(DropAuditEntry e:es) {
            if(e.getDecision()==DropDecision.ALLOW)a++;
            else d++;
            Long n=m.get(e.getItemId());
            m.put(e.getItemId(), n==null?1:n+1);
        }
        allowed=a;
        denied=d;
        byItem=java.util.Collections.unmodifiableMap(m);
    }
    public long getAllowed() {
        return allowed;
    }
    public long getDenied() {
        return denied;
    }
    public java.util.Map<String, Long> getByItem() {
        return byItem;
    }
}
