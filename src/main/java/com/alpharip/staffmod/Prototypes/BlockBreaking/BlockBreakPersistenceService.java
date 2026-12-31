package com.alpharip.staffmod.Prototypes.BlockBreaking;
public final class BlockBreakPersistenceService {
    private final BlockBreakStore store;
    public BlockBreakPersistenceService(BlockBreakStore s) {
        if(s==null)throw new IllegalArgumentException("store required");
        store=s;
    }
    public void save(BlockBreakService s) {
        store.save(new BlockBreakSnapshot(s.settings().isEnabled(), s.settings().isDefaultAllow(), s.registry().ordered(), s.history()));
    }
    public BlockBreakSnapshot load() {
        return store.load();
    }
}
