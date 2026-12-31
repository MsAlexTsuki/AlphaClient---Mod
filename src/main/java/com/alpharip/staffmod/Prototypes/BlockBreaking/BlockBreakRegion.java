package com.alpharip.staffmod.Prototypes.BlockBreaking;
public final class BlockBreakRegion {
    public final String id, worldId;
    public final int minX, minY, minZ, maxX, maxY, maxZ;
    public BlockBreakRegion(String id, String w, int x1, int y1, int z1, int x2, int y2, int z2) {
        this.id=id;
        worldId=w;
        minX=Math.min(x1, x2);
        maxX=Math.max(x1, x2);
        minY=Math.min(y1, y2);
        maxY=Math.max(y1, y2);
        minZ=Math.min(z1, z2);
        maxZ=Math.max(z1, z2);
    }
    public boolean contains(String world, int x, int y, int z) {
        return worldId.equals(world)&&x>=minX&&x<=maxX&&y>=minY&&y<=maxY&&z>=minZ&&z<=maxZ;
    }
}
