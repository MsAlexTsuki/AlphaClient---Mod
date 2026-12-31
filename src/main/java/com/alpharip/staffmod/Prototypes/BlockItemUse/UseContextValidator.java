package com.alpharip.staffmod.prototypes.blockitemuse;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Produces explicit validation errors for untrusted event contexts. */
public final class UseContextValidator {
    public List<String> validate(UseContext context) {
        List<String> errors = new ArrayList<String>();
        if (context == null) {
            errors.add("Context is required.");
            return Collections.unmodifiableList(errors);
        }
        if (context.getEventId() == null || context.getEventId().trim().isEmpty()) {
            errors.add("Event ID is required.");
        }
        if (context.getTimestamp() < 0L) {
            errors.add("Timestamp cannot be negative.");
        }
        if (context.getActor() == null || context.getActor().getId().trim().isEmpty()) {
            errors.add("Actor identity is required.");
        }
        if (context.getItem() == null) {
            errors.add("Item is required.");
        } else {
            if (context.getItem().getId().trim().isEmpty()) errors.add("Item ID is required.");
            if (context.getItem().getAmount() < 1) errors.add("Item amount must be positive.");
        }
        if (context.getTarget() == null) errors.add("Target descriptor is required.");
        if (context.getAction() == null) errors.add("Use action is required.");
        return Collections.unmodifiableList(errors);
    }
}
