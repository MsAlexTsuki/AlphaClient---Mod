package com.alpharip.staffmod.prototypes.anticheatclientside.detectioneventcorrelator;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Calculates descriptive counts without assigning meaning to reference strings. */
public final class DetectionEventCorrelationAnalyzer {
    private final DetectionEventCorrelationValidator validator =
            new DetectionEventCorrelationValidator();

    public DetectionEventCorrelationResult analyze(List<String> entries,
            DetectionEventCorrelationSettings settings) {
        DetectionEventCorrelationValidation validation =
                validator.validate(entries, settings);
        if (!validation.isValid()) {
            return new DetectionEventCorrelationResult(validation,
                    new DetectionEventCorrelationStatistics(0, 0, 0, 0));
        }

        Set<String> distinct = new HashSet<String>();
        int empty = 0;
        for (String entry : entries) {
            distinct.add(entry);
            if (entry.isEmpty()) {
                empty++;
            }
        }
        int count = entries.size();
        int uniqueCount = distinct.size();
        DetectionEventCorrelationStatistics statistics =
                new DetectionEventCorrelationStatistics(count, uniqueCount,
                        count - uniqueCount, empty);
        return new DetectionEventCorrelationResult(validation, statistics);
    }
}
