package com.alpharip.staffmod.staffops.ideas;

/** Immutable validation and statistics result. */
public final class InteractionAnalysisResult {
    private final InteractionValidation validation;
    private final InteractionStatistics statistics;

    public InteractionAnalysisResult(InteractionValidation validation,
            InteractionStatistics statistics) {
        this.validation = validation;
        this.statistics = statistics;
    }

    public InteractionValidation getValidation() { return validation; }
    public InteractionStatistics getStatistics() { return statistics; }
    public boolean isValid() { return validation != null && validation.isValid(); }
}
