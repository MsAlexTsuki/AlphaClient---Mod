package com.alpharip.staffmod.prototypes.blockcounterhud;
import java.util.*;
public final class BlockCounterInventorySnapshot {
    private final String playerId, world;
    private final long capturedAt, tick;
    private final List<BlockCounterItem>items;
    public BlockCounterInventorySnapshot(String player, String world, long time, long tick, List<BlockCounterItem>items) {
        playerId=c(player);
        this.world=c(world);
        capturedAt=time;
        this.tick=tick;
        this.items=Collections.unmodifiableList(new ArrayList<BlockCounterItem>(items==null?Collections.<BlockCounterItem>emptyList():items));
    }
    private static String c(String s) {
        return s==null?"":s.trim();
    }
    public String getPlayerId() {
        return playerId;
    }
    public String getWorld() {
        return world;
    }
    public long getCapturedAt() {
        return capturedAt;
    }
    public long getTick() {
        return tick;
    }
    public List<BlockCounterItem>getItems() {
        return items;
    }
}
