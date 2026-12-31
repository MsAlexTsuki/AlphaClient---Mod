package com.alpharip.staffmod.staffops.ideas;

/** Immutable validation and optional statistics result. */
public final class InteractionTimingAnalysisResult {
    private final InteractionTimingValidation validation;
    private final InteractionTimingStatistics statistics;

    public InteractionTimingAnalysisResult(InteractionTimingValidation validation,
            InteractionTimingStatistics statistics) {
        this.validation = validation;
        this.statistics = statistics;
    }

    public InteractionTimingValidation getValidation() { return validation; }
    public InteractionTimingStatistics getStatistics() { return statistics; }
    public boolean isValid() { return validation != null && validation.isValid(); }
}
