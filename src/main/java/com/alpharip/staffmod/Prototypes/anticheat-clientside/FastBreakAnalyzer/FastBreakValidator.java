package com.alpharip.staffmod.prototypes.anticheatclientside.fastbreakanalyzer;

import java.util.ArrayList;
import java.util.List;

/** Validates analysis inputs without rewriting recorded durations. */
public final class FastBreakValidator {
    public FastBreakValidation validate(FastBreakSnapshot snapshot, FastBreakAnalysisSettings settings) {
        List<String> issues = new ArrayList<String>();
        if (snapshot == null) issues.add("Break-duration snapshot is missing.");
        if (settings == null) issues.add("Analysis settings are missing.");
        else if (settings.getMaximumSamples() <= 0) issues.add("Maximum sample count must be greater than zero.");

        if (snapshot != null) {
            if (settings != null && settings.getMaximumSamples() > 0
                    && snapshot.size() > settings.getMaximumSamples()) {
                issues.add("Snapshot exceeds the configured maximum sample count.");
            }
            for (Long duration : snapshot.getDurationsMillis()) {
                if (duration == null) {
                    issues.add("Snapshot contains a null duration.");
                    break;
                }
                if (duration.longValue() < 0L) {
                    issues.add("Snapshot contains a negative duration.");
                    break;
                }
            }
        }
        return new FastBreakValidation(issues);
    }
}
