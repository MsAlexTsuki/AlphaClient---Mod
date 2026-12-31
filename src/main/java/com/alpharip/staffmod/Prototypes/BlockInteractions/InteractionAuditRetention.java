package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionAuditRetention {
    public java.util.List<InteractionAuditEntry> retain(java.util.List<InteractionAuditEntry> source, int max) {
        if(max<1)throw new IllegalArgumentException();
        java.util.List<InteractionAuditEntry> out=new java.util.ArrayList<InteractionAuditEntry>();
        for(InteractionAuditEntry e:source) {
            if(out.size()==max)break;
            out.add(e);
        }
        return java.util.Collections.unmodifiableList(out);
    }
}
