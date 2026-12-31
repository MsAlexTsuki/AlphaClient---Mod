package com.alpharip.staffmod.prototypes.anticheatclientside.detectioncorrelationengine;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Performs deterministic descriptive analysis over supplied correlation groups. */
public final class DetectionCorrelationAnalyzer {
    private final DetectionCorrelationValidator validator =
            new DetectionCorrelationValidator();

    public DetectionCorrelationResult analyze(
            Map<String, ? extends List<String>> source,
            DetectionCorrelationSettings settings) {
        DetectionCorrelationValidation validation = validator.validate(source, settings);
        List<DetectionCorrelationGroup> groups = new ArrayList<DetectionCorrelationGroup>();
        if (!validation.isValid()) {
            return new DetectionCorrelationResult(validation, groups,
                    new DetectionCorrelationStatistics(0, 0, 0, 0, 0));
        }

        int signalCount = 0;
        int largest = 0;
        Set<String> unique = new HashSet<String>();
        for (Map.Entry<String, ? extends List<String>> entry : source.entrySet()) {
            List<String> labels = entry.getValue();
            groups.add(new DetectionCorrelationGroup(entry.getKey(), labels));
            signalCount += labels.size();
            largest = Math.max(largest, labels.size());
            unique.addAll(labels);
        }
        int uniqueCount = unique.size();
        DetectionCorrelationStatistics statistics =
                new DetectionCorrelationStatistics(groups.size(), signalCount,
                        uniqueCount, signalCount - uniqueCount, largest);
        return new DetectionCorrelationResult(validation, groups, statistics);
    }
}
