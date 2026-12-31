package com.alpharip.staffmod.prototypes.blockcontaineraccess;
public final class ContainerAccessRuleMatcher {
    public boolean matches(ContainerAccessRule r, ContainerAccessContext c) {
        if(r==null||c==null||!r.isEnabled()||!c.isValid()||!r.getActions().contains(c.getAction()))return false;
        ContainerAccessSubject s=c.getSubject();
        ContainerAccessTarget t=c.getTarget();
        if(!r.getPlayers().isEmpty()&&!r.getPlayers().contains(s.getId()))return false;
        if(!r.getGroups().isEmpty()&&!intersects(r.getGroups(), s.getGroups()))return false;
        if(!r.getRoles().isEmpty()&&!intersects(r.getRoles(), s.getRoles()))return false;
        if(!r.getTypes().isEmpty()&&!r.getTypes().contains(t.getType()))return false;
        if(!r.getWorlds().isEmpty()&&!r.getWorlds().contains(t.getWorld()))return false;
        if(!r.getDimensions().isEmpty()&&!r.getDimensions().contains(t.getDimension()))return false;
        if(!r.getRegions().isEmpty()&&!r.getRegions().contains(t.getRegion()))return false;
        return !r.isOwnerOnly()||s.getId().equals(t.getOwner());
    }
    private boolean intersects(java.util.Set<String>a, java.util.Set<String>b) {
        for(String v:a)if(b.contains(v))return true;
        return false;
    }
}
