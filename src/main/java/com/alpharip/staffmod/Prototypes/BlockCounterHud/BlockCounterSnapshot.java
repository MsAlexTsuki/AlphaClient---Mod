package com.alpharip.staffmod.prototypes.blockcounterhud;
public final class BlockCounterSnapshot {
    private final BlockCounterSettings settings;
    private final BlockCounterInventorySnapshot inventory;
    private final BlockCounterAggregate aggregate;
    private final long sequence;
    public BlockCounterSnapshot(BlockCounterSettings s, BlockCounterInventorySnapshot i, BlockCounterAggregate a, long seq) {
        settings=s;
        inventory=i;
        aggregate=a;
        sequence=seq;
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
}
