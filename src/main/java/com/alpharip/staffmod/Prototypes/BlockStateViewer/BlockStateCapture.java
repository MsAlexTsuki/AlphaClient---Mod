package com.alpharip.staffmod.prototypes.blockstateviewer;

/** Runtime-neutral capture DTO; Minecraft objects must be translated by an external adapter. */
public final class BlockStateCapture {
    public final String registryId,displayName,worldId,dimensionId;
    public final int x,y,z,metadata,light;
    public final float hardness;
    public final long capturedAt;
    public BlockStateCapture(String registryId,String displayName,String worldId,String dimensionId,
            int x,int y,int z,int metadata,float hardness,int light,long capturedAt){
        this.registryId=registryId;this.displayName=displayName;this.worldId=worldId;this.dimensionId=dimensionId;
        this.x=x;this.y=y;this.z=z;this.metadata=metadata;this.hardness=hardness;this.light=light;this.capturedAt=capturedAt;
    }
}
