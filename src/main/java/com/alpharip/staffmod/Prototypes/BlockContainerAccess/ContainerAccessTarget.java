package com.alpharip.staffmod.prototypes.blockcontaineraccess;
public final class ContainerAccessTarget {
    private final String id, type, world, owner, region;
    private final int dimension, x, y, z;
    public ContainerAccessTarget(String id, String type, String world, int dimension, int x, int y, int z, String owner, String region) {
        this.id=c(id);
        this.type=c(type);
        this.world=c(world);
        this.dimension=dimension;
        this.x=x;
        this.y=y;
        this.z=z;
        this.owner=c(owner);
        this.region=c(region);
    }
    private static String c(String s) {
        return s==null?"":s.trim();
    }
    public String getId() {
        return id;
    }
    public String getType() {
        return type;
    }
    public String getWorld() {
        return world;
    }
    public int getDimension() {
        return dimension;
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
    public String getOwner() {
        return owner;
    }
    public String getRegion() {
        return region;
    }
}
