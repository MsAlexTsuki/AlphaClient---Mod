package com.alpharip.staffmod.prototypes.anticheatclientside.flyanalyzer;

import com.alpharip.staffmod.staffops.ideas.FlyAnalyzer;
import java.util.ArrayList;
import java.util.List;

/** Checks analysis inputs without applying flight/cheat thresholds to observations. */
public final class FlyValidator {
    public FlyValidation validate(FlyObservationSnapshot snapshot, FlyAnalysisSettings settings) {
        List<String> issues = new ArrayList<String>();
        if (snapshot == null) {
            issues.add("Observation snapshot is missing.");
        }
        if (settings == null) {
            issues.add("Analysis settings are missing.");
        } else if (settings.getMaximumObservations() <= 0) {
            issues.add("Maximum observation count must be greater than zero.");
        }
        if (snapshot != null) {
            if (settings != null && settings.getMaximumObservations() > 0
                    && snapshot.size() > settings.getMaximumObservations()) {
                issues.add("Snapshot exceeds the configured analysis observation limit.");
            }
            for (int i = 0; i < snapshot.getObservations().size(); i++) {
                FlyAnalyzer.Observation observation = snapshot.getObservations().get(i);
                if (observation == null) issues.add("Observation at index " + i + " is null.");
            }
        }
        return new FlyValidation(issues);
    }
}
