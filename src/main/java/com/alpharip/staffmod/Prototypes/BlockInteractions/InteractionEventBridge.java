package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionEventBridge {
    private final InteractionEventAdapter adapter;
    private final InteractionService service;
    public InteractionEventBridge(InteractionEventAdapter a, InteractionService s) {
        adapter=a;
        service=s;
    }
    public InteractionResult onInteraction(InteractionEventData e) {
        if(e==null)return null;
        InteractionContext c=adapter.adapt(e);
        return c==null?null:service.evaluate(c);
    }
}
