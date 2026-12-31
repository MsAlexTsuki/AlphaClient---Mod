package com.alpharip.staffmod.prototypes.blockplacing;
/** Converts event DTO data into normalized policy context. */
public final class PlacementEventAdapter  {
    public PlacementContext adapt(PlacementEventData e) {
        if(e==null)throw new IllegalArgumentException("event");
        return new PlacementContext(e.eventId,new PlacementActor(e.actorId,e.actorName,e.mode,e.groups),new PlacementItem(e.itemId,e.category,e.metadata,e.amount),new PlacementLocation(e.world,e.dimension,e.x,e.y,e.z,e.region),e.action,e.timestamp);

    }

}
