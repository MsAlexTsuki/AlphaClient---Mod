package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionEventAdapter {
    public InteractionContext adapt(InteractionEventData d) {
        if(d==null)return null;
        return new InteractionContext(d.id, d.timestamp, new InteractionActor(d.actorId, d.actorName, d.groups), new InteractionTarget(d.world, d.dimension, d.blockId, d.x, d.y, d.z, d.ownerId, d.regionId), d.action);
    }
}
