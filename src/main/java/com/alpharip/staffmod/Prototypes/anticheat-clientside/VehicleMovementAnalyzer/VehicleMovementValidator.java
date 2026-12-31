package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.List;

/** Checks structural and numeric input validity only. */
public final class VehicleMovementValidator {
    public VehicleMovementValidation validate(
            VehicleMovementSnapshot snapshot, VehicleMovementSettings settings) {
        List<VehicleMovementIssue> issues = new ArrayList<VehicleMovementIssue>();
        if (snapshot == null) {
            issues.add(new VehicleMovementIssue(
                    "SNAPSHOT_REQUIRED", "A snapshot is required.", -1));
        }
        if (settings == null) {
            issues.add(new VehicleMovementIssue(
                    "SETTINGS_REQUIRED", "Analysis settings are required.", -1));
        }
        if (snapshot == null || settings == null) {
            return new VehicleMovementValidation(issues);
        }
        if (settings.getMaximumSamples() <= 0) {
            issues.add(new VehicleMovementIssue(
                    "INVALID_SAMPLE_LIMIT", "Maximum samples must be greater than zero.", -1));
        } else if (snapshot.size() > settings.getMaximumSamples()) {
            issues.add(new VehicleMovementIssue(
                    "SAMPLE_LIMIT_EXCEEDED",
                    "Snapshot exceeds the configured sample limit.", -1));
        }
        for (int i = 0; i < snapshot.size(); i++) {
            Double value = snapshot.getValues().get(i);
            if (value == null) {
                issues.add(new VehicleMovementIssue(
                        "NULL_SAMPLE", "Snapshot contains a null observation.", i));
            } else if (Double.isNaN(value) || Double.isInfinite(value)) {
                issues.add(new VehicleMovementIssue(
                        "NON_FINITE_SAMPLE", "Snapshot contains a non-finite observation.", i));
            }
        }
        return new VehicleMovementValidation(issues);
    }
}
