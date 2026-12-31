package com.alpharip.staffmod.prototypes.blockinteractions;

/** Entry point for callers that already have a normalized interaction context. */
public final class InteractionController {
    private final InteractionService service;

    public InteractionController(InteractionService service) {
        if (service == null) {
            throw new IllegalArgumentException("Interaction service is required.");
        }
        this.service = service;
    }

    public InteractionEventOutcome handle(InteractionContext context) {
        return new InteractionEventOutcome(service.evaluate(context));
    }
}
