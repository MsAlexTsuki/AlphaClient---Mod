package com.alpharip.staffmod.prototypes.blockstateviewer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Immutable description of one observed block state, independent of Minecraft classes. */
public final class BlockStateSnapshot {
    private final String registryId,displayName,worldId,dimensionId;
    private final int x,y,z,metadata,light;
    private final float hardness;
    private final long capturedAt;
    private final List<BlockStateProperty> properties;
    public BlockStateSnapshot(String registryId,String displayName,String worldId,String dimensionId,
            int x,int y,int z,int metadata,float hardness,int light,long capturedAt,List<BlockStateProperty> properties) {
        if(registryId==null||registryId.trim().isEmpty())throw new IllegalArgumentException("registryId is required");
        this.registryId=registryId.trim();this.displayName=clean(displayName);this.worldId=clean(worldId);this.dimensionId=clean(dimensionId);
        this.x=x;this.y=y;this.z=z;this.metadata=metadata;this.hardness=hardness;this.light=Math.max(0,Math.min(15,light));this.capturedAt=capturedAt;
        List<BlockStateProperty> copy=properties==null?new ArrayList<BlockStateProperty>():new ArrayList<BlockStateProperty>(properties);
        Collections.sort(copy,new Comparator<BlockStateProperty>(){public int compare(BlockStateProperty a,BlockStateProperty b){return a.getName().compareToIgnoreCase(b.getName());}});
        this.properties=Collections.unmodifiableList(copy);
    }
    private static String clean(String s){return s==null?"":s.trim();}
    public String getRegistryId(){return registryId;} public String getDisplayName(){return displayName;}
    public String getWorldId(){return worldId;} public String getDimensionId(){return dimensionId;}
    public int getX(){return x;} public int getY(){return y;} public int getZ(){return z;}
    public int getMetadata(){return metadata;} public float getHardness(){return hardness;} public int getLight(){return light;}
    public long getCapturedAt(){return capturedAt;} public List<BlockStateProperty> getProperties(){return properties;}
    public String getPosition(){return x+", "+y+", "+z;}
    public String getProperty(String name){for(BlockStateProperty p:properties)if(p.getName().equalsIgnoreCase(name))return p.getValue();return null;}
}
