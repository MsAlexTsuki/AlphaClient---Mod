package com.alpharip.staffmod.Prototypes.BlockBreaking;

/** Composition root for the standalone block-break restriction prototype. */
public final class BlockBreakModule {
    private final BlockBreakService service = new BlockBreakService();
    private final BlockBreakProfileManager profiles = new BlockBreakProfileManager();
    private final BlockBreakRegionRegistry regions = new BlockBreakRegionRegistry();
    private final BlockBreakPersistenceService persistence =
            new BlockBreakPersistenceService(new InMemoryBlockBreakStore());
    private final BlockBreakReportFormatter reports = new BlockBreakReportFormatter();

    public BlockBreakService service() {
        return service;
    }

    public BlockBreakProfileManager profiles() {
        return profiles;
    }

    public BlockBreakRegionRegistry regions() {
        return regions;
    }

    public BlockBreakPersistenceService persistence() {
        return persistence;
    }

    public BlockBreakReportFormatter reports() {
        return reports;
    }

    public BlockBreakAdminService admin(BlockBreakPermission permission) {
        return new BlockBreakAdminService(service, permission);
    }

    public BlockBreakResult evaluate(BlockBreakContext context, BlockBreakPermission permission) {
        return service.evaluate(context, permission);
    }
}
