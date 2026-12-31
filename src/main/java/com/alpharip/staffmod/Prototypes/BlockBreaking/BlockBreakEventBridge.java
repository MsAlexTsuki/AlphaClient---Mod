package com.alpharip.staffmod.Prototypes.BlockBreaking;

/**
 * Framework-neutral event bridge. A real Forge adapter must provide the event
 * conversion and cancellation operations.
 */
public final class BlockBreakEventBridge {
    private final BlockBreakService service;
    private final BlockBreakEventAdapter adapter;

    public BlockBreakEventBridge(BlockBreakService service, BlockBreakEventAdapter adapter) {
        if (service == null || adapter == null) {
            throw new IllegalArgumentException("Service and event adapter are required.");
        }
        this.service = service;
        this.adapter = adapter;
    }

    public BlockBreakResult onBreak(Object event) {
        if (event == null) {
            return service.evaluate(null);
        }
        BlockBreakContext context = adapter.toContext(event);
        BlockBreakResult result = service.evaluate(context);
        if (result.isBlocked()) {
            adapter.cancel(event);
        }
        return result;
    }
}
