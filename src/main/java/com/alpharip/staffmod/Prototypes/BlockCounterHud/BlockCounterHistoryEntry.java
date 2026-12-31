package com.alpharip.staffmod.prototypes.blockcounterhud;
public final class BlockCounterHistoryEntry {
    private final long timestamp;
    private final int total, types;
    private final String player, world;
    public BlockCounterHistoryEntry(long t, int total, int types, String p, String w) {
        timestamp=t;
        this.total=total;
        this.types=types;
        player=p;
        world=w;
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
