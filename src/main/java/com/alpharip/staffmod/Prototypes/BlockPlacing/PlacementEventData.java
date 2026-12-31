package com.alpharip.staffmod.prototypes.blockplacing;
/** Runtime-neutral DTO populated by a future Minecraft event adapter. */
public final class PlacementEventData  {
    
     public final String eventId,actorId,actorName,mode,world,region,itemId,category;
    public final java.util.Set<String> groups;
    public final int dimension,x,y,z,metadata,amount;
    public final PlacementAction action;
    public final long timestamp;
    
     public PlacementEventData(String eventId,String actorId,String actorName,String mode,java.util.Set<String> groups,String world,String region,int dimension,int x,int y,int z,String itemId,String category,int metadata,int amount,PlacementAction action,long timestamp) {
        this.eventId=eventId;
        this.actorId=actorId;
        this.actorName=actorName;
        this.mode=mode;
        this.groups=groups;
        this.world=world;
        this.region=region;
        this.dimension=dimension;
        this.x=x;
        this.y=y;
        this.z=z;
        this.itemId=itemId;
        this.category=category;
        this.metadata=metadata;
        this.amount=amount;
        this.action=action;
        this.timestamp=timestamp;

    }
    

}
