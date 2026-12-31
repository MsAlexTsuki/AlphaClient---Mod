package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionRegion {
    private final String id, world;
    private final int minX, minY, minZ, maxX, maxY, maxZ;
    public InteractionRegion(String id, String world, int x1, int y1, int z1, int x2, int y2, int z2) {
        if(id==null||world==null)throw new IllegalArgumentException();
        this.id=id;
        this.world=world;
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
    public boolean contains(InteractionTarget t) {
        return t!=null&&world.equals(t.getWorld())&&t.getX()>=minX&&t.getX()<=maxX&&t.getY()>=minY&&t.getY()<=maxY&&t.getZ()>=minZ&&t.getZ()<=maxZ;
    }
}
