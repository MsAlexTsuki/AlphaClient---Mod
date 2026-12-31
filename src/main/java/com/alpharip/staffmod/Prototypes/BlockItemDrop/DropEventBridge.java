package com.alpharip.staffmod.prototypes.blockitemdrop;

/** Connects neutral drop event data to the policy service. */
public final class DropEventBridge {
    private final DropEventAdapter adapter;
    private final DropService service;

    public DropEventBridge(DropEventAdapter adapter, DropService service) {
        if (adapter == null || service == null) {
            throw new IllegalArgumentException("Drop event bridge dependencies are required.");
        }
        this.adapter = adapter;
        this.service = service;
    }

    public DropResult onDrop(DropEventData event) {
        if (event == null) {
            return null;
        }
        DropContext context = adapter.adapt(event);
        return context == null ? null : service.evaluate(context);
    }
}
