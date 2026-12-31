package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropProfileManager {
    private final java.util.Map<String, DropProfile> profiles=new java.util.LinkedHashMap<String, DropProfile>();
    public synchronized void register(DropProfile p) {
        if(p==null)throw new IllegalArgumentException();
        profiles.put(p.getId(), p);
    }
    public synchronized DropProfile get(String id) {
        return profiles.get(id);
    }
    public synchronized boolean remove(String id) {
        return profiles.remove(id)!=null;
    }
    public synchronized java.util.List<DropProfile> all() {
        return java.util.Collections.unmodifiableList(new java.util.ArrayList<DropProfile>(profiles.values()));
    }
}
