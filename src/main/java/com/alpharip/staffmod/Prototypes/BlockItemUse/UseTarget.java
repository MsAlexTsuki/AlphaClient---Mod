package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseTarget {
    private final UseTargetType type;
    private final String id, world, dimension, region;
    private final int x, y, z;
    public UseTarget(UseTargetType t, String i, String w, String d, String r, int x, int y, int z) {
        type=t==null?UseTargetType.UNKNOWN:t;
        id=i;
        world=w;
        dimension=d;
        region=r;
        this.x=x;
        this.y=y;
        this.z=z;
    }
    public UseTargetType getType() {
        return type;
    }
    public String getId() {
        return id;
    }
    public String getWorld() {
        return world;
    }
    public String getDimension() {
        return dimension;
    }
    public String getRegion() {
        return region;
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
}
