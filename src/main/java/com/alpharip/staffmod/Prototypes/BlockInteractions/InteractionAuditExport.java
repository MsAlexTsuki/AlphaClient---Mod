package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionAuditExport {
    public java.util.List<String> export(java.util.List<InteractionAuditEntry> es) {
        java.util.List<String> out=new java.util.ArrayList<String>();
        out.add("timestamp,actor,action,block,world,x,y,z,decision,reason,rule");
        for(InteractionAuditEntry e:es)out.add(e.getTimestamp()+","+safe(e.getActorId())+","+e.getAction()+","+safe(e.getBlockId())+","+safe(e.getWorld())+","+e.getX()+","+e.getY()+","+e.getZ()+","+e.getDecision()+","+e.getReason()+","+safe(e.getRuleId()));
        return java.util.Collections.unmodifiableList(out);
    }
    private String safe(String s) {
        return s==null?"":s.replace(",", " ");
    }
}
