package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropRuleMatcher {
    public boolean matches(DropRule r, DropContext c) {
        if(r==null||c==null||!r.isEnabled()||!c.isValid())return false;
        DropActor a=c.getActor();
        DropItem i=c.getItem();
        DropLocation l=c.getLocation();
        if(r.getActorId()!=null&&!r.getActorId().equals(a.getId()))return false;
        if(r.getGroup()!=null&&!a.getGroups().contains(r.getGroup()))return false;
        if(r.getWorld()!=null&&!r.getWorld().equals(l.getWorld()))return false;
        if(r.getDimension()!=null&&!r.getDimension().equals(l.getDimension()))return false;
        if(r.getItemId()!=null&&!r.getItemId().equals(i.getItemId()))return false;
        if(r.getRegion()!=null&&!r.getRegion().equals(l.getRegion()))return false;
        if(r.getCategory()!=null&&r.getCategory()!=i.getCategory())return false;
        if(r.getGameMode()!=null&&r.getGameMode()!=a.getGameMode())return false;
        if(r.getAction()!=null&&r.getAction()!=c.getAction())return false;
        if(r.getCause()!=null&&r.getCause()!=c.getCause())return false;
        return i.getAmount()>=r.getMinAmount()&&i.getAmount()<=r.getMaxAmount();
    }
}
