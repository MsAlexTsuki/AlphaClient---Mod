package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.List;

/** Validates only structural and numeric properties defined by this prototype. */
public final class TeleportMovementValidator {
    public TeleportMovementValidation validate(
            TeleportMovementSnapshot snapshot,
            TeleportMovementSettings settings) {
        List<TeleportMovementIssue> issues = new ArrayList<TeleportMovementIssue>();
        if (snapshot == null) {
            issues.add(new TeleportMovementIssue(
                    "SNAPSHOT_REQUIRED", "A snapshot is required.", -1));
        }
        if (settings == null) {
            issues.add(new TeleportMovementIssue(
                    "SETTINGS_REQUIRED", "Analysis settings are required.", -1));
        }
        if (snapshot == null || settings == null) {
            return new TeleportMovementValidation(issues);
        }
        if (settings.getMaximumSamples() <= 0) {
            issues.add(new TeleportMovementIssue(
                    "INVALID_SAMPLE_LIMIT", "Maximum samples must be greater than zero.", -1));
        } else if (snapshot.size() > settings.getMaximumSamples()) {
            issues.add(new TeleportMovementIssue(
                    "SAMPLE_LIMIT_EXCEEDED",
                    "Snapshot contains more values than the configured maximum.", -1));
        }
        for (int i = 0; i < snapshot.getValues().size(); i++) {
            Double value = snapshot.getValues().get(i);
            if (value == null) {
                issues.add(new TeleportMovementIssue(
                        "NULL_SAMPLE", "Snapshot contains a null observation.", i));
            } else if (Double.isNaN(value) || Double.isInfinite(value)) {
                issues.add(new TeleportMovementIssue(
                        "NON_FINITE_SAMPLE", "Snapshot contains a non-finite observation.", i));
            }
        }
        return new TeleportMovementValidation(issues);
    }
}
