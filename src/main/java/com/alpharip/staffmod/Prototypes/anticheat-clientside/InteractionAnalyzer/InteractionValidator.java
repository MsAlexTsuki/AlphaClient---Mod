package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.List;

/** Checks snapshot structure and configured analysis bounds, not cheat behavior. */
public final class InteractionValidator {
    public InteractionValidation validate(
            InteractionSnapshot snapshot, InteractionAnalysisSettings settings) {
        List<String> issues = new ArrayList<String>();
        if (snapshot == null) {
            issues.add("Interaction snapshot is missing.");
        }
        if (settings == null) {
            issues.add("Analysis settings are missing.");
        }

        if (snapshot != null) {
            if (settings != null && settings.getMaximumInteractions() <= 0) {
                issues.add("Maximum interaction count must be greater than zero.");
            } else if (settings != null
                    && snapshot.size() > settings.getMaximumInteractions()) {
                issues.add("Snapshot exceeds the configured analysis limit.");
            }

            for (int i = 0; i < snapshot.getInteractions().size(); i++) {
                if (snapshot.getInteractions().get(i) == null) {
                    issues.add("Snapshot contains a null interaction at index " + i + ".");
                }
            }
        }
        return new InteractionValidation(issues);
    }
}
