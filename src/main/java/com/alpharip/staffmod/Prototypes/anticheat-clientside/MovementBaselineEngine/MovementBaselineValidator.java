package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.List;

/** Validates analysis inputs without changing recorded observations. */
public final class MovementBaselineValidator {
    public MovementBaselineValidation validate(MovementBaselineSnapshot snapshot,
                                               MovementBaselineSettings settings) {
        List<String> messages = new ArrayList<String>();
        if (snapshot == null) {
            messages.add("Snapshot is missing.");
        }
        if (settings == null) {
            messages.add("Analysis settings are missing.");
        }
        if (settings != null && settings.getMaximumSamples() <= 0) {
            messages.add("Maximum sample count must be greater than zero.");
        }
        if (snapshot != null && settings != null && settings.getMaximumSamples() > 0
                && snapshot.size() > settings.getMaximumSamples()) {
            messages.add("Snapshot exceeds the configured analysis sample limit.");
        }
        if (snapshot != null) {
            for (int i = 0; i < snapshot.size(); i++) {
                Double value = snapshot.getObservations().get(i);
                if (value == null || Double.isNaN(value.doubleValue())
                        || Double.isInfinite(value.doubleValue())) {
                    messages.add("Snapshot contains a null or non-finite value at index " + i + ".");
                }
            }
        }
        return new MovementBaselineValidation(messages);
    }
}
