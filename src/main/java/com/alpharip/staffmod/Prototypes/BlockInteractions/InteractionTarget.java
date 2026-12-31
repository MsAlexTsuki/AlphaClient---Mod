package com.alpharip.staffmod.prototypes.blockinteractions;

/** Normalized block target and optional ownership/region metadata. */
public final class InteractionTarget {
    private final String world;
    private final String dimension;
    private final String blockId;
    private final String ownerId;
    private final String regionId;
    private final int x;
    private final int y;
    private final int z;

    public InteractionTarget(
            String world,
            String dimension,
            String blockId,
            int x,
            int y,
            int z,
            String ownerId,
            String regionId) {
        this.world = clean(world);
        this.dimension = clean(dimension);
        this.blockId = clean(blockId);
        this.x = x;
        this.y = y;
        this.z = z;
        this.ownerId = clean(ownerId);
        this.regionId = clean(regionId);
    }

    public String getWorld() {
        return world;
    }

    public String getDimension() {
        return dimension;
    }

    public String getBlockId() {
        return blockId;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getZ() {
        return z;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getRegionId() {
        return regionId;
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }
}
