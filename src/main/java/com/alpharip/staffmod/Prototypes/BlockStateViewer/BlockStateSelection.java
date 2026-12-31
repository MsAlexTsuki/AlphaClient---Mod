package com.alpharip.staffmod.prototypes.blockstateviewer;

/** Selected block identity and world position. */
public final class BlockStateSelection {
    private final String targetId,worldId;
    private final int x,y,z;
    public BlockStateSelection(String targetId,String worldId,int x,int y,int z){
        if(targetId==null||targetId.trim().isEmpty())throw new IllegalArgumentException("targetId is required");
        this.targetId=targetId.trim();this.worldId=worldId==null?"":worldId.trim();this.x=x;this.y=y;this.z=z;
    }
    public String getTargetId(){return targetId;} public String getWorldId(){return worldId;}
    public int getX(){return x;} public int getY(){return y;} public int getZ(){return z;}
}
