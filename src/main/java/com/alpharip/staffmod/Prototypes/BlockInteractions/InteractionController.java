package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionController {
    private final InteractionService service;
    public InteractionController(InteractionService s) {
        service=s;
    }
    public InteractionEventOutcome handle(InteractionContext c) {
        return new InteractionEventOutcome(service.evaluate(c));
    }
}
