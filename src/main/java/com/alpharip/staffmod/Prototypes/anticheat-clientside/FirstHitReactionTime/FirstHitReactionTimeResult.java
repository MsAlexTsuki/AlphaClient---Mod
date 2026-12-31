package com.alpharip.staffmod.prototypes.anticheatclientside.firsthitreactiontime;

/** Immutable validation and optional first-hit reaction-time summary. */
public final class FirstHitReactionTimeResult {
    private final FirstHitReactionTimeValidation validation;
    private final FirstHitReactionTimeStatistics statistics;

    public FirstHitReactionTimeResult(FirstHitReactionTimeValidation validation,
            FirstHitReactionTimeStatistics statistics) {
        this.validation = validation;
        this.statistics = statistics;
    }

    public FirstHitReactionTimeValidation getValidation() { return validation; }
    public FirstHitReactionTimeStatistics getStatistics() { return statistics; }
    public boolean isValid() { return validation != null && validation.isValid() && statistics != null; }
    public boolean isPending() {
        return isValid() && statistics.isObservationAvailable() && !statistics.isFirstHitAvailable();
    }
}
