package com.alpharip.staffmod.Prototypes.BlockBreaking;
import java.util.*;
public final class BlockBreakProfileManager {
    private final Map<String, BlockBreakProfile>profiles=new LinkedHashMap<String, BlockBreakProfile>();
    public synchronized void put(BlockBreakProfile p) {
        if(p==null||p.id==null||p.id.trim().isEmpty())throw new IllegalArgumentException("profile id required");
        profiles.put(p.id, p);
    }
    public synchronized BlockBreakProfile get(String id) {
        return profiles.get(id);
    }
    public synchronized boolean remove(String id) {
        return profiles.remove(id)!=null;
    }
    public synchronized List<BlockBreakProfile>list() {
        return Collections.unmodifiableList(new ArrayList<BlockBreakProfile>(profiles.values()));
    }
}
