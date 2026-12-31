package com.alpharip.staffmod.prototypes.anticheatclientside.groundmovementanalyzer;

import java.util.ArrayList;
import java.util.List;

/** Validates analysis inputs without inventing ground-state or movement heuristics. */
public final class GroundMovementValidator {
    public GroundMovementValidation validate(GroundMovementSnapshot snapshot,
            GroundMovementAnalysisSettings settings) {
        List<String> issues = new ArrayList<String>();
        if (snapshot == null) issues.add("Ground-movement snapshot is missing.");
        if (settings == null) {
            issues.add("Analysis settings are missing.");
        } else if (settings.getMaximumObservations() <= 0) {
            issues.add("Maximum observation count must be greater than zero.");
        }
        if (snapshot != null) {
            if (settings != null && settings.getMaximumObservations() > 0
                    && snapshot.size() > settings.getMaximumObservations()) {
                issues.add("Snapshot exceeds the configured analysis limit.");
            }
            for (int i = 0; i < snapshot.size(); i++) {
                Double value = snapshot.getObservations().get(i);
                if (value == null) {
                    issues.add("Observation at index " + i + " is null.");
                } else if (Double.isNaN(value) || Double.isInfinite(value)) {
                    issues.add("Observation at index " + i + " is not finite.");
                }
            }
        }
        return new GroundMovementValidation(issues);
    }
}
