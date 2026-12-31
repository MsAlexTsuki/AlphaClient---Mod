package com.alpharip.staffmod.prototypes.anticheatclientside.detectioncorrelationengine;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** Validates configured limits and the externally supplied group snapshot. */
public final class DetectionCorrelationValidator {
    public DetectionCorrelationValidation validate(
            Map<String, ? extends List<String>> groups,
            DetectionCorrelationSettings settings) {
        List<String> issues = new ArrayList<String>();
        if (groups == null) {
            issues.add("Correlation groups are missing.");
            return new DetectionCorrelationValidation(issues);
        }
        if (settings == null) {
            issues.add("Analysis settings are missing.");
        } else {
            if (settings.getMaximumGroups() < 1) {
                issues.add("Maximum groups must be at least 1.");
            }
            if (settings.getMaximumSignals() < 1) {
                issues.add("Maximum signals must be at least 1.");
            }
            if (groups.size() > settings.getMaximumGroups()) {
                issues.add("Group count exceeds the configured maximum.");
            }
        }
        long total = 0L;
        for (Map.Entry<String, ? extends List<String>> entry : groups.entrySet()) {
            if (entry.getKey() == null || entry.getKey().trim().isEmpty()) {
                issues.add("A correlation key is null or blank.");
            }
            List<String> labels = entry.getValue();
            if (labels == null) {
                issues.add("A correlation group has a null signal list.");
                continue;
            }
            total += labels.size();
            for (String label : labels) {
                if (label == null || label.trim().isEmpty()) {
                    issues.add("A correlation group contains a null or blank signal label.");
                    break;
                }
            }
        }
        if (settings != null && settings.getMaximumSignals() > 0
                && total > settings.getMaximumSignals()) {
            issues.add("Signal count exceeds the configured maximum.");
        }
        return new DetectionCorrelationValidation(issues);
    }
}
