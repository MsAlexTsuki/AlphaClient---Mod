package com.alpharip.staffmod.Prototypes.BlockBreaking;
import java.util.*;
public final class BlockBreakRegionRegistry {
    private final Map<String, BlockBreakRegion>regions=new LinkedHashMap<String, BlockBreakRegion>();
    public synchronized void put(BlockBreakRegion r) {
        if(r==null||r.id==null||r.id.trim().isEmpty())throw new IllegalArgumentException("region id required");
        regions.put(r.id, r);
    }
    public synchronized boolean remove(String id) {
        return regions.remove(id)!=null;
    }
    public synchronized boolean contains(String world, int x, int y, int z) {
        for(BlockBreakRegion r:regions.values())if(r.contains(world, x, y, z))return true;
        return false;
    }
    public synchronized List<BlockBreakRegion>list() {
        return Collections.unmodifiableList(new ArrayList<BlockBreakRegion>(regions.values()));
    }
}
