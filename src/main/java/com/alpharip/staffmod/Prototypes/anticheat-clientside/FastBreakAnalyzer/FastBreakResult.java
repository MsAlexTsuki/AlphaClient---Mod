package com.alpharip.staffmod.prototypes.anticheatclientside.fastbreakanalyzer;

/** Immutable validation and descriptive-statistics result. */
public final class FastBreakResult {
    private final FastBreakValidation validation;
    private final FastBreakStatistics statistics;

    public FastBreakResult(FastBreakValidation validation, FastBreakStatistics statistics) {
        this.validation = validation;
        this.statistics = statistics;
    }

    public FastBreakValidation getValidation() { return validation; }
    public FastBreakStatistics getStatistics() { return statistics; }
    public boolean isValid() {
        return validation != null && validation.isValid() && statistics != null;
    }
}
