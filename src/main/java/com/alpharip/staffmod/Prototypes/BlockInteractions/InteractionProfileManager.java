package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionProfileManager {
    private final java.util.Map<String, InteractionProfile> profiles=new java.util.LinkedHashMap<String, InteractionProfile>();
    public synchronized void register(InteractionProfile p) {
        if(p==null)throw new IllegalArgumentException();
        profiles.put(p.getId(), p);
    }
    public synchronized InteractionProfile get(String id) {
        return profiles.get(id);
    }
    public synchronized boolean remove(String id) {
        return profiles.remove(id)!=null;
    }
    public synchronized java.util.List<InteractionProfile> all() {
        return java.util.Collections.unmodifiableList(new java.util.ArrayList<InteractionProfile>(profiles.values()));
    }
}
