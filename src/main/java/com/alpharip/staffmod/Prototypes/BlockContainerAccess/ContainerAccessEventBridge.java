package com.alpharip.staffmod.prototypes.blockcontaineraccess;

/** Framework-neutral bridge; a concrete Forge event adapter is not included. */
public final class ContainerAccessEventBridge {
    private final ContainerAccessService service;
    private final ContainerAccessEventAdapter adapter;

    public ContainerAccessEventBridge(ContainerAccessService service, ContainerAccessEventAdapter adapter) {
        if (service == null || adapter == null) {
            throw new IllegalArgumentException("Service and event adapter are required.");
        }
        this.service = service;
        this.adapter = adapter;
    }

    public ContainerAccessResult handle(Object event) {
        if (event == null) {
            return null;
        }
        ContainerAccessContext context = adapter.toContext(event);
        if (context == null) {
            return null;
        }
        ContainerAccessResult result = service.evaluate(context);
        if (result != null && !result.isAllowed()) {
            adapter.cancel(event, result.getEvaluation().getMessage());
        }
        return result;
    }
}
