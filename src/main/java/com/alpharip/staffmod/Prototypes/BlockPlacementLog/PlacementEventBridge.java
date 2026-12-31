package com.alpharip.staffmod.Prototypes.BlockPlacementLog;

/** Caller-driven bridge; it does not register Forge hooks. */
public final class PlacementEventBridge {
    private final PlacementEventAdapter adapter;
    private final PlacementLogService service;

    public PlacementEventBridge(PlacementEventAdapter adapter, PlacementLogService service) {
        if (adapter == null || service == null) throw new IllegalArgumentException("dependencies required");
        this.adapter = adapter;
        this.service = service;
    }
    public PlacementRecord accept(PlacementEventData event) {
        return service.record(adapter.adapt(event));
    }
}
