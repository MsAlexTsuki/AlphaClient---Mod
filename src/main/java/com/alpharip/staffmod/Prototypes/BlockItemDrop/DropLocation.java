package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropLocation {
    private final String world, dimension, region;
    private final int x, y, z;
    public DropLocation(String w, String d, int x, int y, int z, String r) {
        world=w;
        dimension=d;
        this.x=x;
        this.y=y;
        this.z=z;
        region=r;
    }
    public String getWorld() {
        return world;
    }
    public String getDimension() {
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
    public String getRegion() {
        return region;
    }
}
