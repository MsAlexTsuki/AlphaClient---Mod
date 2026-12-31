package com.alpharip.staffmod.Prototypes.BlockPlacementLog;

/** World-scoped integer block coordinates. */
public final class PlacementPosition {
    private final String world;
    private final int dimension;
    private final int x;
    private final int y;
    private final int z;

    public PlacementPosition(String world, int dimension, int x, int y, int z) {
        if (world == null || world.trim().isEmpty()) throw new IllegalArgumentException("world required");
        this.world = world.trim();
        this.dimension = dimension;
        this.x = x;
        this.y = y;
        this.z = z;
    }
    public String getWorld() { return world; }
    public int getDimension() { return dimension; }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getZ() { return z; }
    public String key() { return world + ":" + dimension + ":" + x + ":" + y + ":" + z; }
}
