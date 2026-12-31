package com.alpharip.staffmod.prototypes.anticheatclientside.detectioneventcorrelator;

import java.util.ArrayList;
import java.util.List;

/** Checks analysis settings and the supplied event-reference snapshot. */
public final class DetectionEventCorrelationValidator {
    public DetectionEventCorrelationValidation validate(
            List<String> entries, DetectionEventCorrelationSettings settings) {
        List<String> issues = new ArrayList<String>();
        if (entries == null) {
            issues.add("Event-reference snapshot is missing.");
            return new DetectionEventCorrelationValidation(issues);
        }
        if (settings == null) {
            issues.add("Analysis settings are missing.");
        } else {
            if (settings.getMaximumEntries() < 1) {
                issues.add("Maximum entry count must be at least 1.");
            } else if (entries.size() > settings.getMaximumEntries()) {
                issues.add("Snapshot exceeds the configured maximum entry count.");
            }
        }
        for (int i = 0; i < entries.size(); i++) {
            if (entries.get(i) == null) {
                issues.add("Snapshot contains a null entry at index " + i + ".");
            }
        }
        return new DetectionEventCorrelationValidation(issues);
    }
}
