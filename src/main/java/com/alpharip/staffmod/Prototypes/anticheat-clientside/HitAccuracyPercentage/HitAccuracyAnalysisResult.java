package com.alpharip.staffmod.prototypes.anticheatclientside.hitaccuracypercentage;

/** Immutable validation and optional hit-accuracy statistics. */
public final class HitAccuracyAnalysisResult {
    private final HitAccuracyValidation validation;
    private final HitAccuracyStatistics statistics;

    public HitAccuracyAnalysisResult(HitAccuracyValidation validation,
            HitAccuracyStatistics statistics) {
        this.validation = validation;
        this.statistics = statistics;
    }

    public HitAccuracyValidation getValidation() { return validation; }
    public HitAccuracyStatistics getStatistics() { return statistics; }
    public boolean isValid() {
        return validation != null && validation.isValid() && statistics != null;
    }
}
