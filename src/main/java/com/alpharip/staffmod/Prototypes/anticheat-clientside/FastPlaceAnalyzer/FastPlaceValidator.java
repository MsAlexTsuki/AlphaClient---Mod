package com.alpharip.staffmod.prototypes.anticheatclientside.fastplaceanalyzer;

import java.util.ArrayList;
import java.util.List;

/**
 * Validates only structural analysis requirements.
 * Negative and out-of-order timestamps remain valid because the source accepted them verbatim.
 */
public final class FastPlaceValidator {
    public FastPlaceValidation validate(FastPlaceSnapshot snapshot, FastPlaceAnalysisSettings settings) {
        List<String> issues = new ArrayList<String>();
        if (snapshot == null) issues.add("Placement timestamp snapshot is missing.");
        if (settings == null) issues.add("Analysis settings are missing.");
        else if (settings.getMaximumTimestamps() <= 0) {
            issues.add("Maximum timestamp count must be greater than zero.");
        }

        if (snapshot != null) {
            if (settings != null && settings.getMaximumTimestamps() > 0
                    && snapshot.size() > settings.getMaximumTimestamps()) {
                issues.add("Snapshot exceeds the configured maximum timestamp count.");
            }
            for (Long timestamp : snapshot.getTimestampsMillis()) {
                if (timestamp == null) {
                    issues.add("Snapshot contains a null timestamp.");
                    break;
                }
            }
        }
        return new FastPlaceValidation(issues);
    }
}
