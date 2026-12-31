package com.alpharip.staffmod.Prototypes.BlockBreaking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Thread-safe registry of named block-break regions. */
public final class BlockBreakRegionRegistry {
    private final Map<String, BlockBreakRegion> regions =
            new LinkedHashMap<String, BlockBreakRegion>();

    public synchronized void put(BlockBreakRegion region) {
        if (region == null || region.id == null || region.id.trim().isEmpty()) {
            throw new IllegalArgumentException("Region ID is required.");
        }
        regions.put(region.id, region);
    }

    public synchronized boolean remove(String id) {
        return id != null && regions.remove(id) != null;
    }

    public synchronized boolean contains(String world, int x, int y, int z) {
        for (BlockBreakRegion region : regions.values()) {
            if (region.contains(world, x, y, z)) {
                return true;
            }
        }
        return false;
    }

    public synchronized List<BlockBreakRegion> list() {
        return Collections.unmodifiableList(
                new ArrayList<BlockBreakRegion>(regions.values()));
    }
}
