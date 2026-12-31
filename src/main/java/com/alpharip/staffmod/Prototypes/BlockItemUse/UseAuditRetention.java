package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseAuditRetention {
    public java.util.List<UseAuditEntry> retain(java.util.List<UseAuditEntry> es, long cutoff) {
        java.util.List<UseAuditEntry> out=new java.util.ArrayList<UseAuditEntry>();
        for(UseAuditEntry e:es)if(e.getTime()>=cutoff)out.add(e);
        return java.util.Collections.unmodifiableList(out);
    }
}
