package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionEventData {
    public final String id, actorId, actorName, world, dimension, blockId, ownerId, regionId;
    public final int x, y, z;
    public final long timestamp;
    public final InteractionAction action;
    public final java.util.Set<String> groups;
    public InteractionEventData(String id, String actorId, String actorName, String world, String dimension, String blockId, int x, int y, int z, String owner, String region, long time, InteractionAction action, java.util.Set<String> groups) {
        this.id=id;
        this.actorId=actorId;
        this.actorName=actorName;
        this.world=world;
        this.dimension=dimension;
        this.blockId=blockId;
        this.x=x;
        this.y=y;
        this.z=z;
        ownerId=owner;
        regionId=region;
        timestamp=time;
        this.action=action;
        this.groups=groups;
    }
}
