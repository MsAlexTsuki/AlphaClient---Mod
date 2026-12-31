package com.alpharip.staffmod.prototypes.anticheatclientside.groundmovementanalyzer;

/** Immutable validation and optional descriptive statistics result. */
public final class GroundMovementAnalysisResult {
    private final GroundMovementValidation validation;
    private final GroundMovementStatistics statistics;

    public GroundMovementAnalysisResult(GroundMovementValidation validation,
            GroundMovementStatistics statistics) {
        this.validation = validation;
        this.statistics = statistics;
    }
    public GroundMovementValidation getValidation() { return validation; }
    public GroundMovementStatistics getStatistics() { return statistics; }
    public boolean isValid() {
        return validation != null && validation.isValid() && statistics != null;
    }
}
