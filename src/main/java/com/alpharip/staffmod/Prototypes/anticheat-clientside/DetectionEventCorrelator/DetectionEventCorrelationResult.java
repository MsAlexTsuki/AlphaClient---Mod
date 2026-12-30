package com.alpharip.staffmod.prototypes.anticheatclientside.detectioneventcorrelator;

/** Immutable outcome of descriptive event-reference analysis. */
public final class DetectionEventCorrelationResult {
    private final DetectionEventCorrelationValidation validation;
    private final DetectionEventCorrelationStatistics statistics;

    public DetectionEventCorrelationResult(DetectionEventCorrelationValidation validation,
            DetectionEventCorrelationStatistics statistics) {
        this.validation = validation;
        this.statistics = statistics;
    }

    public DetectionEventCorrelationValidation getValidation() { return validation; }
    public DetectionEventCorrelationStatistics getStatistics() { return statistics; }
    public boolean isValid() { return validation != null && validation.isValid(); }
}
