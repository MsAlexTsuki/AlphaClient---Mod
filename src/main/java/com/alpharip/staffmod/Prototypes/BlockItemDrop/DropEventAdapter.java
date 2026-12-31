package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropEventAdapter {
    public DropContext adapt(DropEventData d) {
        if(d==null)return null;
        return new DropContext(d.id, d.timestamp, new DropActor(d.actorId, d.actorName, d.groups, d.mode), new DropItem(d.itemId, d.itemName, d.category, d.amount, d.metadata), new DropLocation(d.world, d.dimension, d.x, d.y, d.z, d.region), d.action, d.cause);
    }
}
