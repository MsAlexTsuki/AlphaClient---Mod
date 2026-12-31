package com.alpharip.staffmod.Prototypes.BlockBreaking;

/** Process-local snapshot store; data is lost when the process ends. */
public final class InMemoryBlockBreakStore implements BlockBreakStore {
    private BlockBreakSnapshot snapshot;

    @Override
    public synchronized void save(BlockBreakSnapshot replacement) {
        if (replacement == null) {
            throw new IllegalArgumentException("Block-break snapshot is required.");
        }
        snapshot = replacement;
    }

    @Override
    public synchronized BlockBreakSnapshot load() {
        return snapshot;
    }
}
