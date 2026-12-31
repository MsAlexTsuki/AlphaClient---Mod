package com.alpharip.staffmod.prototypes.blockcontaineraccess;
public final class ContainerAccessRegion {
    private final String id, world;
    private final int dimension, minX, maxX, minY, maxY, minZ, maxZ;
    public ContainerAccessRegion(String id, String world, int dimension, int x1, int y1, int z1, int x2, int y2, int z2) {
        this.id=id==null?"":id.trim();
        this.world=world==null?"":world.trim();
        this.dimension=dimension;
        minX=Math.min(x1, x2);
        maxX=Math.max(x1, x2);
        minY=Math.min(y1, y2);
        maxY=Math.max(y1, y2);
        minZ=Math.min(z1, z2);
        maxZ=Math.max(z1, z2);
    }
    public String getId() {
        return id;
    }
    public boolean contains(ContainerAccessTarget t) {
        return t!=null&&world.equals(t.getWorld())&&dimension==t.getDimension()&&t.getX()>=minX&&t.getX()<=maxX&&t.getY()>=minY&&t.getY()<=maxY&&t.getZ()>=minZ&&t.getZ()<=maxZ;
    }
}
