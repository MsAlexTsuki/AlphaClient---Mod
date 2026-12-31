package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseController {
    private final UseService service;
    public UseController(UseService s) {
        service=s;
    }
    public UseEventOutcome handle(UseContext c) {
        return new UseEventOutcome(service.evaluate(c));
    }
}
