package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropController {
    private final DropService service;
    public DropController(DropService s) {
        service=s;
    }
    public DropEventOutcome handle(DropContext c) {
        return new DropEventOutcome(service.evaluate(c));
    }
}
