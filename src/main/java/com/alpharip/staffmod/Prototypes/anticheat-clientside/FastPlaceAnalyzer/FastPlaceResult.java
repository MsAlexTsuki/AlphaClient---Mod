package com.alpharip.staffmod.prototypes.anticheatclientside.fastplaceanalyzer;

/** Immutable validation and optional placement-interval statistics. */
public final class FastPlaceResult {
    private final FastPlaceValidation validation;
    private final FastPlaceStatistics statistics;

    public FastPlaceResult(FastPlaceValidation validation, FastPlaceStatistics statistics) {
        this.validation = validation;
        this.statistics = statistics;
    }

    public FastPlaceValidation getValidation() { return validation; }
    public FastPlaceStatistics getStatistics() { return statistics; }
    public boolean isValid() {
        return validation != null && validation.isValid() && statistics != null;
    }
}
