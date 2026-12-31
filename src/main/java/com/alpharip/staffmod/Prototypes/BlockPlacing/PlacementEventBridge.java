package com.alpharip.staffmod.prototypes.blockplacing;
/** Caller-driven bridge; it does not register Forge listeners. */
public final class PlacementEventBridge  {
    private final PlacementEventAdapter adapter;
    private final PlacementService service;
    public PlacementEventBridge(PlacementEventAdapter a,PlacementService s) {
        adapter=a;
        service=s;

    }
    public PlacementEventOutcome handle(PlacementEventData e) {
        PlacementContext c=adapter.adapt(e);
        return new PlacementEventOutcome(c,service.evaluate(c));

    }

}
