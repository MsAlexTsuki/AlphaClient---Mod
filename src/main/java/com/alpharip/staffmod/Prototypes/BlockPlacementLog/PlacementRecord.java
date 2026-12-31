package com.alpharip.staffmod.Prototypes.BlockPlacementLog;

/** Immutable audit record for one observed block placement. */
public final class PlacementRecord {
    private final String eventId, playerId, playerName, blockId, blockName, metadata, source;
    private final PlacementPosition position;
    private final long timestamp;

    public PlacementRecord(String eventId, String playerId, String playerName, String blockId,
            String blockName, String metadata, PlacementPosition position, long timestamp, String source) {
        this.eventId = required(eventId);
        this.playerId = required(playerId);
        this.blockId = required(blockId);
        if (position == null || timestamp < 0) throw new IllegalArgumentException("position and valid timestamp required");
        this.playerName = clean(playerName);
        this.blockName = clean(blockName);
        this.metadata = clean(metadata);
        this.position = position;
        this.timestamp = timestamp;
        this.source = clean(source);
    }
    private static String required(String value) {
        if (value == null || value.trim().isEmpty()) throw new IllegalArgumentException("required value missing");
        return value.trim();
    }
    private static String clean(String value) { return value == null ? "" : value.trim(); }
    public String getEventId() { return eventId; }
    public String getPlayerId() { return playerId; }
    public String getPlayerName() { return playerName; }
    public String getBlockId() { return blockId; }
    public String getBlockName() { return blockName; }
    public String getMetadata() { return metadata; }
    public PlacementPosition getPosition() { return position; }
    public long getTimestamp() { return timestamp; }
    public String getSource() { return source; }
}
