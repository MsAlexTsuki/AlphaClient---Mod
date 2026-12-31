package com.alpharip.staffmod.prototypes.blockplacing;
/** World, dimension, coordinates and externally resolved region. */
public final class PlacementLocation  {
    
     private final String world,region;
     private final int dimension,x,y,z;
    
     public PlacementLocation(String world,int dimension,int x,int y,int z,String region) {
        if(world==null||world.trim().isEmpty())throw new IllegalArgumentException("world");
        this.world=world;
        this.dimension=dimension;
        this.x=x;
        this.y=y;
        this.z=z;
        this.region=region==null?"":region;

    }
    
     public String getWorld() {
        return world;

    }
     public String getRegion() {
        return region;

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
    

}
