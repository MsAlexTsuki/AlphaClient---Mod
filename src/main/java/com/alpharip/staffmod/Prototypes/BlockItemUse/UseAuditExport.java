package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseAuditExport {
    public java.util.List<String> export(java.util.List<UseAuditEntry> es) {
        java.util.List<String> out=new java.util.ArrayList<String>();
        out.add("time,actor,item,target,action,hand,phase,decision,reason,rule");
        for(UseAuditEntry e:es)out.add(e.getTime()+","+safe(e.getActor())+","+safe(e.getItem())+","+safe(e.getTarget())+","+e.getAction()+","+e.getHand()+","+e.getPhase()+","+e.getDecision()+","+e.getReason()+","+safe(e.getRule()));
        return java.util.Collections.unmodifiableList(out);
    }
    private String safe(String s) {
        return s==null?"":s.replace(",", " ");
    }
}
