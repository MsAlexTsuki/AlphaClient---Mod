package com.alpharip.staffmod.prototypes.blockitemdrop;

/** Entry point for callers that already have a normalized drop context. */
public final class DropController {
    private final DropService service;

    public DropController(DropService service) {
        if (service == null) {
            throw new IllegalArgumentException("Drop service is required.");
        }
        this.service = service;
    }

    public DropEventOutcome handle(DropContext context) {
        return new DropEventOutcome(service.evaluate(context));
    }
}
