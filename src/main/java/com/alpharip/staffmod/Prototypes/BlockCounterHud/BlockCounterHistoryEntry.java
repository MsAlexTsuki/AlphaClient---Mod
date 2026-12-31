package com.alpharip.staffmod.prototypes.blockcounterhud;

/** Immutable summary of one inventory refresh. */
public final class BlockCounterHistoryEntry {
    private final long timestamp;
    private final int total;
    private final int types;
    private final String player;
    private final String world;

    public BlockCounterHistoryEntry(
            long timestamp,
            int total,
            int types,
            String player,
            String world) {
        this.timestamp = timestamp;
        this.total = total;
        this.types = types;
        this.player = player == null ? "" : player.trim();
        this.world = world == null ? "" : world.trim();
    }

    public long getTimestamp() {
        return timestamp;
    }

    public int getTotal() {
        return total;
    }

    public int getTypes() {
        return types;
    }

    public String getPlayer() {
        return player;
    }

    public String getWorld() {
        return world;
    }
}
