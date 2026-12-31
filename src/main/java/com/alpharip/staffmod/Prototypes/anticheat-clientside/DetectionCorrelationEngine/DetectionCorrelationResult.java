package com.alpharip.staffmod.prototypes.anticheatclientside.detectioncorrelationengine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable aggregate returned by a correlation analysis. */
public final class DetectionCorrelationResult {
    private final DetectionCorrelationValidation validation;
    private final List<DetectionCorrelationGroup> groups;
    private final DetectionCorrelationStatistics statistics;

    public DetectionCorrelationResult(DetectionCorrelationValidation validation,
            List<DetectionCorrelationGroup> groups,
            DetectionCorrelationStatistics statistics) {
        this.validation = validation;
        this.groups = Collections.unmodifiableList(
                new ArrayList<DetectionCorrelationGroup>(groups));
        this.statistics = statistics;
    }

    public DetectionCorrelationValidation getValidation() { return validation; }
    public List<DetectionCorrelationGroup> getGroups() { return groups; }
    public DetectionCorrelationStatistics getStatistics() { return statistics; }
    public boolean isValid() { return validation != null && validation.isValid(); }
}
