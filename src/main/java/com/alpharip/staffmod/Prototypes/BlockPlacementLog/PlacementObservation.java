package com.alpharip.staffmod.Prototypes.BlockPlacementLog;

/** Normalized event input before validation and record creation. */
public final class PlacementObservation {
    public final String eventId, blockId, blockName, metadata, source;
    public final PlacementActor actor;
    public final PlacementPosition position;
    public final long timestamp;

    public PlacementObservation(String eventId, PlacementActor actor, String blockId,
            String blockName, String metadata, PlacementPosition position, long timestamp, String source) {
        this.eventId = eventId;
        this.actor = actor;
        this.blockId = blockId;
        this.blockName = blockName;
        this.metadata = metadata;
        this.position = position;
        this.timestamp = timestamp;
        this.source = source;
    }
}
