package com.alpharip.staffmod.prototypes.anticheatclientside.flyanalyzer;

/** Immutable combination of structural validation and optional movement statistics. */
public final class FlyAnalysisResult {
    private final FlyValidation validation;
    private final FlyMovementStatistics statistics;

    public FlyAnalysisResult(FlyValidation validation, FlyMovementStatistics statistics) {
        this.validation = validation;
        this.statistics = statistics;
    }
    public FlyValidation getValidation() { return validation; }
    public FlyMovementStatistics getStatistics() { return statistics; }
    public boolean isValid() {
        return validation != null && validation.isValid() && statistics != null;
    }
}
