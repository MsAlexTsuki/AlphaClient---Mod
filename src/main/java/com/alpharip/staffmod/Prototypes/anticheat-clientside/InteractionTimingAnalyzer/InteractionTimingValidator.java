package com.alpharip.staffmod.staffops.ideas;

import java.util.ArrayList;
import java.util.List;

/** Validates structure and analysis bounds without assigning semantic meaning to samples. */
public final class InteractionTimingValidator {
    public InteractionTimingValidation validate(InteractionTimingSnapshot snapshot,
            InteractionTimingAnalysisSettings settings) {
        List<String> issues = new ArrayList<String>();
        if (snapshot == null) issues.add("Timing snapshot is missing.");
        if (settings == null) issues.add("Analysis settings are missing.");

        if (settings != null) {
            if (settings.getMaximumSamples() <= 0)
                issues.add("Maximum sample count must be greater than zero.");
            if (settings.getHistogramBuckets() <= 0)
                issues.add("Histogram bucket count must be greater than zero.");
        }

        if (snapshot != null) {
            if (settings != null && settings.getMaximumSamples() > 0
                    && snapshot.size() > settings.getMaximumSamples())
                issues.add("Snapshot exceeds the configured analysis sample limit.");
            for (int i = 0; i < snapshot.getSamples().size(); i++) {
                Long sample = snapshot.getSamples().get(i);
                if (sample == null) {
                    issues.add("Snapshot contains a null sample at index " + i + ".");
                } else if (sample.longValue() < 0L) {
                    issues.add("Snapshot contains a negative sample at index " + i + ".");
                }
            }
        }
        return new InteractionTimingValidation(issues);
    }
}
