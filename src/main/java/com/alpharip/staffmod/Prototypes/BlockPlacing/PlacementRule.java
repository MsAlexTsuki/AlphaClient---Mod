package com.alpharip.staffmod.prototypes.blockplacing;
/** Immutable conjunctive policy rule; null criteria are wildcards. */
public final class PlacementRule  {
    
     public final String id,reason,actor,group,world,region,item,category,mode;
     public final Integer dimension,minY,maxY;
     public final PlacementAction action;
     public final PlacementDecision decision;
     public final int priority;
    
     public PlacementRule(String id,String reason,String actor,String group,String world,String region,String item,String category,String mode,Integer dimension,Integer minY,Integer maxY,PlacementAction action,PlacementDecision decision,int priority) {
        if(id==null||id.trim().isEmpty()||reason==null||reason.trim().isEmpty()||decision==null)throw new IllegalArgumentException("Required rule field missing.");
        if(minY!=null&&maxY!=null&&minY>maxY)throw new IllegalArgumentException("Invalid height range.");
        this.id=id;
        this.reason=reason;
        this.actor=actor;
        this.group=group;
        this.world=world;
        this.region=region;
        this.item=item;
        this.category=category;
        this.mode=mode;
        this.dimension=dimension;
        this.minY=minY;
        this.maxY=maxY;
        this.action=action;
        this.decision=decision;
        this.priority=priority;

    }
    

}
