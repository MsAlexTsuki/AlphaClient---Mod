package com.alpharip.staffmod.prototypes.blockplacing;
/** Matches all specified rule criteria against one placement context. */
public final class PlacementRuleMatcher  {
    
     private boolean eq(String a,String b) {
        return a==null||a.equals(b);

    }
    
     public boolean matches(PlacementRule r,PlacementContext c) {
        if(!eq(r.actor,c.getActor().getId())||!eq(r.world,c.getLocation().getWorld())||!eq(r.region,c.getLocation().getRegion())||!eq(r.item,c.getItem().getId())||!eq(r.category,c.getItem().getCategory())||!eq(r.mode,c.getActor().getMode()))return false;
        if(r.group!=null&&!c.getActor().getGroups().contains(r.group))return false;
        if(r.dimension!=null&&r.dimension.intValue()!=c.getLocation().getDimension())return false;
        if(r.minY!=null&&c.getLocation().getY()<r.minY)return false;
        if(r.maxY!=null&&c.getLocation().getY()>r.maxY)return false;
        return r.action==null||r.action==c.getAction();

    }
    

}
