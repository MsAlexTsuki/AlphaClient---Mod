package com.alpharip.staffmod.Prototypes.BlockPlacementLog;

/** Composition root wiring repository, validation, history and event adapter. */
public final class PlacementLogModule {
    private final PlacementRepository repository;
    private final PlacementLogService service;
    private final PlacementHistoryService history;
    private final PlacementEventAdapter adapter;
    private final PlacementEventBridge bridge;

    public PlacementLogModule(int capacity) {
        repository = new InMemoryPlacementRepository(capacity);
        service = new PlacementLogService(repository, new PlacementValidator(), true);
        history = new PlacementHistoryService(repository);
        adapter = new PlacementEventAdapter();
        bridge = new PlacementEventBridge(adapter, service);
    }
    public PlacementRepository getRepository() { return repository; }
    public PlacementLogService getService() { return service; }
    public PlacementHistoryService getHistory() { return history; }
    public PlacementEventAdapter getAdapter() { return adapter; }
    public PlacementEventBridge getBridge() { return bridge; }
}
