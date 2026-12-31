package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionTarget {
    private final String world, dimension, blockId, ownerId, regionId;
    private final int x, y, z;
    public InteractionTarget(String w, String d, String b, int x, int y, int z, String o, String r) {
        world=w;
        dimension=d;
        blockId=b;
        this.x=x;
        this.y=y;
        this.z=z;
        ownerId=o;
        regionId=r;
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
}
