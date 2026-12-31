package com.alpharip.staffmod.Prototypes.BlockBreaking;

/** Snapshot persistence boundary. The included store is process-local. */
public final class BlockBreakPersistenceService {
    private final BlockBreakStore store;

    public BlockBreakPersistenceService(BlockBreakStore store) {
        if (store == null) {
            throw new IllegalArgumentException("store required");
        }
        this.store = store;
    }

    public void save(BlockBreakService service) {
        if (service == null) {
            throw new IllegalArgumentException("service required");
        }
        BlockBreakSnapshot snapshot = new BlockBreakSnapshot(
                service.settings().isEnabled(),
                service.settings().isDefaultAllow(),
                service.registry().ordered(),
                service.history());
        store.save(snapshot);
    }

    public BlockBreakSnapshot load() {
        return store.load();
    }
}
