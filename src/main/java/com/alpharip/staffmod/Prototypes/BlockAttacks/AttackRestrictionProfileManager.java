package com.alpharip.staffmod.Prototypes.BlockAttacks;
import java.util.*;
public final class AttackRestrictionProfileManager {
    private final Map<String, AttackRestrictionProfile>profiles=new LinkedHashMap<String, AttackRestrictionProfile>();
    public synchronized boolean put(AttackRestrictionProfile p) {
        if(p==null||p.getId()==null||p.getId().trim().isEmpty())return false;
        profiles.put(p.getId(), p);
        return true;
    }
    public synchronized AttackRestrictionProfile get(String id) {
        return profiles.get(id);
    }
    public synchronized boolean remove(String id) {
        return profiles.remove(id)!=null;
    }
    public synchronized List<AttackRestrictionProfile>list() {
        return Collections.unmodifiableList(new ArrayList<AttackRestrictionProfile>(profiles.values()));
    }
}
