package com.alpharip.staffmod.staffops.ideas;

/** Immutable validation-aware descriptive analysis result. */
public final class MovementConsistencyAnalysisResult {
    private final MovementConsistencyValidation validation;
    private final MovementConsistencyStatistics statistics;
    public MovementConsistencyAnalysisResult(MovementConsistencyValidation validation,
                                             MovementConsistencyStatistics statistics) {
        this.validation=validation; this.statistics=statistics;
    }
    public MovementConsistencyValidation getValidation(){return validation;}
    public MovementConsistencyStatistics getStatistics(){return statistics;}
    public boolean hasStatistics(){return statistics!=null;}
    public boolean isValid(){return validation!=null && validation.isValid();}
}
