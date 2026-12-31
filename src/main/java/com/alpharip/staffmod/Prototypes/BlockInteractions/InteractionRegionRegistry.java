package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionRegionRegistry {
    private final java.util.Map<String, InteractionRegion> map=new java.util.LinkedHashMap<String, InteractionRegion>();
    public synchronized void put(InteractionRegion r) {
        if(r==null)throw new IllegalArgumentException();
        map.put(r.getId(), r);
    }
    public synchronized InteractionRegion get(String id) {
        return map.get(id);
    }
    public synchronized boolean remove(String id) {
        return map.remove(id)!=null;
    }
    public synchronized java.util.List<InteractionRegion> all() {
        return java.util.Collections.unmodifiableList(new java.util.ArrayList<InteractionRegion>(map.values()));
    }
}
