package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropEventBridge {
    private final DropEventAdapter adapter;
    private final DropService service;
    public DropEventBridge(DropEventAdapter a, DropService s) {
        adapter=a;
        service=s;
    }
    public DropResult onDrop(DropEventData d) {
        if(d==null)return null;
        DropContext c=adapter.adapt(d);
        return c==null?null:service.evaluate(c);
    }
}
