package com.alpharip.staffmod.Prototypes.BlockPlacementLog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Validates the fields required for a useful placement record. */
public final class PlacementValidator {
    public List<String> validate(PlacementObservation observation) {
        List<String> errors = new ArrayList<String>();
        if (observation == null) {
            errors.add("Observation is required.");
            return Collections.unmodifiableList(errors);
        }
        if (blank(observation.eventId)) errors.add("Event ID is required.");
        if (observation.actor == null) errors.add("Actor is required.");
        if (blank(observation.blockId)) errors.add("Block ID is required.");
        if (observation.position == null) errors.add("Position is required.");
        if (observation.timestamp < 0) errors.add("Timestamp cannot be negative.");
        return Collections.unmodifiableList(errors);
    }
    private boolean blank(String value) { return value == null || value.trim().isEmpty(); }
}
