package com.alpharip.staffmod.prototypes.blockstateviewer;

/** Timestamped state capture stored in inspection history. */
public final class BlockStateHistoryEntry {
    private final long sequence;
    private final BlockStateSnapshot snapshot;
    public BlockStateHistoryEntry(long sequence,BlockStateSnapshot snapshot){if(snapshot==null)throw new IllegalArgumentException("snapshot is required");this.sequence=sequence;this.snapshot=snapshot;}
    public long getSequence(){return sequence;} public BlockStateSnapshot getSnapshot(){return snapshot;}
}
