package com.alpharip.staffmod.Prototypes.BlockPlacementLog;

/** Converts event DTO data into a normalized observation. */
public final class PlacementEventAdapter {
    public PlacementObservation adapt(PlacementEventData event) {
        if (event == null) throw new IllegalArgumentException("event is required");
        PlacementActor actor = new PlacementActor(event.playerId, event.playerName);
        PlacementPosition position = new PlacementPosition(event.world, event.dimension,
                event.x, event.y, event.z);
        return new PlacementObservation(event.eventId, actor, event.blockId, event.blockName,
                event.metadata, position, event.timestamp, event.source);
    }
}
