package com.alpharip.staffmod.prototypes.blockplacing;
/** Stores named profiles without activating them implicitly. */
public final class PlacementProfileManager  {
    private final java.util.Map<String,PlacementProfile> profiles=new java.util.LinkedHashMap<String,PlacementProfile>();
    public synchronized void put(PlacementProfile p) {
        if(p==null||profiles.containsKey(p.getId()))throw new IllegalArgumentException("Null or duplicate profile.");
        profiles.put(p.getId(),p);

    }
    public synchronized PlacementProfile get(String id) {
        return profiles.get(id);

    }
    public synchronized java.util.List<PlacementProfile> all() {
        return java.util.Collections.unmodifiableList(new java.util.ArrayList<PlacementProfile>(profiles.values()));

    }

}
