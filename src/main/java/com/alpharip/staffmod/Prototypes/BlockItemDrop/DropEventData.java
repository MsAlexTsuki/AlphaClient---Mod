package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropEventData {
    public final String id, actorId, actorName, itemId, itemName, world, dimension, region;
    public final java.util.Set<String> groups;
    public final DropGameMode mode;
    public final DropItemCategory category;
    public final int amount, metadata, x, y, z;
    public final long timestamp;
    public final DropAction action;
    public final DropCause cause;
    public DropEventData(String id, String actor, String actorName, java.util.Set<String> groups, DropGameMode mode, String item, String itemName, DropItemCategory cat, int amount, int meta, String world, String dimension, int x, int y, int z, String region, long time, DropAction action, DropCause cause) {
        this.id=id;
        actorId=actor;
        this.actorName=actorName;
        this.groups=groups;
        this.mode=mode;
        itemId=item;
        this.itemName=itemName;
        category=cat;
        this.amount=amount;
        metadata=meta;
        this.world=world;
        this.dimension=dimension;
        this.x=x;
        this.y=y;
        this.z=z;
        this.region=region;
        timestamp=time;
        this.action=action;
        this.cause=cause;
    }
}
