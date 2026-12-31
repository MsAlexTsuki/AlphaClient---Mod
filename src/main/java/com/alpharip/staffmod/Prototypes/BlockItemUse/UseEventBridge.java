package com.alpharip.staffmod.prototypes.blockitemuse;

public final class UseEventBridge {
    private final UseEventAdapter adapter;
    private final UseService service;

    public UseEventBridge(UseEventAdapter adapter, UseService service) {
        if (adapter == null || service == null) {
            throw new IllegalArgumentException("Event adapter and service are required.");
        }
        this.adapter = adapter;
        this.service = service;
    }

    public UseResult onItemUse(UseEventData event) {
        if (event == null) return null;
        UseContext context = adapter.adapt(event);
        return context == null ? null : service.evaluate(context);
    }
}
