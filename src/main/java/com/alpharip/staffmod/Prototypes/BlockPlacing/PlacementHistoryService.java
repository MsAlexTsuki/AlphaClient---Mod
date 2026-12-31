package com.alpharip.staffmod.prototypes.blockplacing;
/** Filtered newest-first audit history. */
public final class PlacementHistoryService  {
    private final PlacementAuditLog log;
    public PlacementHistoryService(PlacementAuditLog log) {
        this.log=log;

    }
    public java.util.List<PlacementAuditEntry> query(String actor,String item,PlacementDecision decision,int limit) {
        if(limit<1)throw new IllegalArgumentException("limit");
        java.util.List<PlacementAuditEntry> out=new java.util.ArrayList<PlacementAuditEntry>();
        for(PlacementAuditEntry e:log.snapshot()) {
            PlacementContext c=e.getContext();
            if(actor!=null&&!actor.equals(c.getActor().getId()))continue;
            if(item!=null&&!item.equals(c.getItem().getId()))continue;
            if(decision!=null&&decision!=e.getResult().getDecision())continue;
            out.add(e);
            if(out.size()==limit)break;

        }
        return java.util.Collections.unmodifiableList(out);

    }

}
