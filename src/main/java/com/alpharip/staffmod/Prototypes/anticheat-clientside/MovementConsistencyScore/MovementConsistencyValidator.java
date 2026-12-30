package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.List;

/** Validates externally supplied snapshots and analysis settings. */
public final class MovementConsistencyValidator {
    public MovementConsistencyValidation validate(MovementConsistencySnapshot snapshot,
                                                   MovementConsistencySettings settings) {
        List<String> messages = new ArrayList<String>();
        if (snapshot == null) { messages.add("Snapshot is missing."); }
        if (settings == null) { messages.add("Settings are missing."); }
        if (settings != null && settings.getMaximumValues() <= 0) {
            messages.add("Maximum value count must be greater than zero.");
        }
        if (snapshot != null && settings != null && settings.getMaximumValues() > 0
                && snapshot.getCount() > settings.getMaximumValues()) {
            messages.add("Snapshot exceeds the configured analysis limit.");
        }
        if (snapshot != null) {
            for (int i = 0; i < snapshot.getCount(); i++) {
                Double value = snapshot.getValues().get(i);
                if (value == null || Double.isNaN(value.doubleValue())
                        || Double.isInfinite(value.doubleValue())) {
                    messages.add("Invalid value at index " + i + ".");
                }
            }
        }
        return new MovementConsistencyValidation(messages);
    }
}
