package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.List;

/** Validates finite vector components and strictly increasing timestamps for interval analysis. */
public final class VelocityObservationValidator {
    public VelocityAnalysisValidation validate(VelocityObservationSnapshot snapshot,
                                               VelocityAnalysisSettings settings) {
        List<VelocityAnalysisIssue> issues = new ArrayList<VelocityAnalysisIssue>();
        if (snapshot == null) {
            issues.add(new VelocityAnalysisIssue("SNAPSHOT_REQUIRED",
                    "An observation snapshot is required.", -1));
        }
        if (settings == null) {
            issues.add(new VelocityAnalysisIssue("SETTINGS_REQUIRED",
                    "Analysis settings are required.", -1));
        }
        if (snapshot == null || settings == null) {
            return new VelocityAnalysisValidation(issues);
        }
        if (settings.getMaximumObservations() <= 0) {
            issues.add(new VelocityAnalysisIssue("INVALID_OBSERVATION_LIMIT",
                    "Maximum observations must be greater than zero.", -1));
        } else if (snapshot.size() > settings.getMaximumObservations()) {
            issues.add(new VelocityAnalysisIssue("OBSERVATION_LIMIT_EXCEEDED",
                    "Snapshot exceeds the configured observation limit.", -1));
        }
        long previousTimestamp = 0L;
        boolean hasPrevious = false;
        for (int i = 0; i < snapshot.size(); i++) {
            VelocityAnalyzer.Observation observation = snapshot.getObservations().get(i);
            if (observation == null) {
                issues.add(new VelocityAnalysisIssue("NULL_OBSERVATION",
                        "Snapshot contains a null observation.", i));
                hasPrevious = false;
                continue;
            }
            if (!finite(observation.getX()) || !finite(observation.getY())
                    || !finite(observation.getZ())) {
                issues.add(new VelocityAnalysisIssue("NON_FINITE_VECTOR",
                        "Velocity vector contains a non-finite component.", i));
            }
            if (hasPrevious && observation.getTimestampMillis() <= previousTimestamp) {
                issues.add(new VelocityAnalysisIssue("NON_INCREASING_TIMESTAMP",
                        "Timestamps must increase strictly for interval calculations.", i));
            }
            previousTimestamp = observation.getTimestampMillis();
            hasPrevious = true;
        }
        return new VelocityAnalysisValidation(issues);
    }

    private boolean finite(double value) {
        return !Double.isNaN(value) && !Double.isInfinite(value);
    }
}
