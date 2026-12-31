package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropAuditExport {
    public java.util.List<String> export(java.util.List<DropAuditEntry> es) {
        java.util.List<String> out=new java.util.ArrayList<String>();
        out.add("timestamp,actor,item,amount,world,x,y,z,action,cause,decision,reason,rule");
        for(DropAuditEntry e:es)out.add(e.getTimestamp()+","+safe(e.getActorId())+","+safe(e.getItemId())+","+e.getAmount()+","+safe(e.getWorld())+","+e.getX()+","+e.getY()+","+e.getZ()+","+e.getAction()+","+e.getCause()+","+e.getDecision()+","+e.getReason()+","+safe(e.getRuleId()));
        return java.util.Collections.unmodifiableList(out);
    }
    private String safe(String s) {
        return s==null?"":s.replace(",", " ");
    }
}
