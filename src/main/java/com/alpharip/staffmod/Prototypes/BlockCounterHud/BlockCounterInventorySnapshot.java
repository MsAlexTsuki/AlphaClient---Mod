package com.alpharip.staffmod.prototypes.blockcounterhud;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable inventory capture supplied by a caller or future Minecraft adapter. */
public final class BlockCounterInventorySnapshot {
    private final String playerId;
    private final String world;
    private final long capturedAt;
    private final long tick;
    private final List<BlockCounterItem> items;

    public BlockCounterInventorySnapshot(
            String player,
            String world,
            long time,
            long tick,
            List<BlockCounterItem> items) {
        this.playerId = clean(player);
        this.world = clean(world);
        this.capturedAt = time;
        this.tick = tick;
        this.items = Collections.unmodifiableList(
                new ArrayList<BlockCounterItem>(
                        items == null
                                ? Collections.<BlockCounterItem>emptyList()
                                : items));
    }

    private static String clean(String value) {
        return value == null ? "" : value.trim();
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

    public List<BlockCounterItem> getItems() {
        return items;
    }
}
