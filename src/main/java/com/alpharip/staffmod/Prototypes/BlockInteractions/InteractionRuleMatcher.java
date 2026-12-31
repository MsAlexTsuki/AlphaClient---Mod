package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionRuleMatcher {
    public boolean matches(InteractionRule r, InteractionContext c) {
        if(r==null||c==null||!r.isEnabled()||!c.isValid())return false;
        if(r.getAction()!=null&&r.getAction()!=c.getAction())return false;
        if(r.getActorId()!=null&&!r.getActorId().equals(c.getActor().getId()))return false;
        if(r.getGroup()!=null&&!c.getActor().getGroups().contains(r.getGroup()))return false;
        InteractionTarget t=c.getTarget();
        if(r.getWorld()!=null&&!r.getWorld().equals(t.getWorld()))return false;
        if(r.getDimension()!=null&&!r.getDimension().equals(t.getDimension()))return false;
        if(r.getBlockId()!=null&&!r.getBlockId().equals(t.getBlockId()))return false;
        return r.getRegionId()==null||r.getRegionId().equals(t.getRegionId());
    }
}
