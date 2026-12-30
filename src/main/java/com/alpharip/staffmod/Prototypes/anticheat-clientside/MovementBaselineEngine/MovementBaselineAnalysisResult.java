package com.alpharip.staffmod.staffops.ideas;

/** Validation-aware result; statistics are absent when validation fails or input is empty. */
public final class MovementBaselineAnalysisResult {
    private final MovementBaselineValidation validation;
    private final MovementBaselineStatistics statistics;

    public MovementBaselineAnalysisResult(MovementBaselineValidation validation,
                                          MovementBaselineStatistics statistics) {
        this.validation = validation;
        this.statistics = statistics;
    }

    public MovementBaselineValidation getValidation() { return validation; }
    public MovementBaselineStatistics getStatistics() { return statistics; }
    public boolean hasStatistics() { return statistics != null; }
    public boolean isValid() { return validation != null && validation.isValid(); }
}
