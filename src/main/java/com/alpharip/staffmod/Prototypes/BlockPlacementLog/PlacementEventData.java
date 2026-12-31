package com.alpharip.staffmod.Prototypes.BlockPlacementLog;

/** Runtime-neutral event DTO expected from a future Minecraft placement adapter. */
public final class PlacementEventData {
    public final String eventId, playerId, playerName, blockId, blockName, metadata, world, source;
    public final int dimension, x, y, z;
    public final long timestamp;

    public PlacementEventData(String eventId, String playerId, String playerName, String blockId,
            String blockName, String metadata, String world, int dimension, int x, int y, int z,
            long timestamp, String source) {
        this.eventId = eventId; this.playerId = playerId; this.playerName = playerName;
        this.blockId = blockId; this.blockName = blockName; this.metadata = metadata;
        this.world = world; this.dimension = dimension; this.x = x; this.y = y; this.z = z;
        this.timestamp = timestamp; this.source = source;
    }
}
