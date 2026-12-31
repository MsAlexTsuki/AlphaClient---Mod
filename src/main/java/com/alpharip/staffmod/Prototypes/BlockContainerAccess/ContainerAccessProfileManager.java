package com.alpharip.staffmod.prototypes.blockcontaineraccess;
import java.util.*;
public final class ContainerAccessProfileManager {
    private final Map<String, ContainerAccessProfile>profiles=new LinkedHashMap<String, ContainerAccessProfile>();
    public synchronized boolean register(ContainerAccessProfile p) {
        if(p==null||p.getId().isEmpty()||profiles.containsKey(p.getId()))return false;
        profiles.put(p.getId(), p);
        return true;
    }
    public synchronized ContainerAccessProfile get(String id) {
        return profiles.get(id);
    }
    public synchronized boolean remove(String id) {
        return profiles.remove(id)!=null;
    }
    public synchronized List<ContainerAccessProfile>all() {
        return Collections.unmodifiableList(new ArrayList<ContainerAccessProfile>(profiles.values()));
    }
}
