package com.alpharip.staffmod.prototypes.blockitemuse;

/** Entry point for callers that already have a normalized item-use context. */
public final class UseController {
    private final UseService service;

    public UseController(UseService service) {
        if (service == null) {
            throw new IllegalArgumentException("Use service is required.");
        }
        this.service = service;
    }

    public UseEventOutcome handle(UseContext context) {
        return new UseEventOutcome(service.evaluate(context));
    }
}
