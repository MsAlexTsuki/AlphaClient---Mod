package com.alpharip.staffmod.prototypes.blockcounterhud;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable snapshot of settings, captured inventory, aggregate, history and alerts. */
public final class BlockCounterSnapshot {
    private final BlockCounterSettings settings;
    private final BlockCounterInventorySnapshot inventory;
    private final BlockCounterAggregate aggregate;
    private final long sequence;
    private final List<BlockCounterHistoryEntry> history;
    private final List<BlockCounterAlert> alerts;

    /** Backward-compatible constructor for snapshots created before history/alerts were included. */
    public BlockCounterSnapshot(
            BlockCounterSettings settings,
            BlockCounterInventorySnapshot inventory,
            BlockCounterAggregate aggregate,
            long sequence) {
        this(settings, inventory, aggregate, sequence,
                Collections.<BlockCounterHistoryEntry>emptyList(),
                Collections.<BlockCounterAlert>emptyList());
    }

    public BlockCounterSnapshot(
            BlockCounterSettings settings,
            BlockCounterInventorySnapshot inventory,
            BlockCounterAggregate aggregate,
            long sequence,
            List<BlockCounterHistoryEntry> history,
            List<BlockCounterAlert> alerts) {
        if (settings == null || sequence < 0L || history == null || alerts == null) {
            throw new IllegalArgumentException("Invalid block-counter snapshot state.");
        }
        this.settings = settings;
        this.inventory = inventory;
        this.aggregate = aggregate;
        this.sequence = sequence;
        this.history = Collections.unmodifiableList(
                new ArrayList<BlockCounterHistoryEntry>(history));
        this.alerts = Collections.unmodifiableList(
                new ArrayList<BlockCounterAlert>(alerts));
    }

    public BlockCounterSettings getSettings() {
        return settings;
    }

    public BlockCounterInventorySnapshot getInventory() {
        return inventory;
    }

    public BlockCounterAggregate getAggregate() {
        return aggregate;
    }

    public long getSequence() {
        return sequence;
    }

    public List<BlockCounterHistoryEntry> getHistory() {
        return history;
    }

    public List<BlockCounterAlert> getAlerts() {
        return alerts;
    }
}
