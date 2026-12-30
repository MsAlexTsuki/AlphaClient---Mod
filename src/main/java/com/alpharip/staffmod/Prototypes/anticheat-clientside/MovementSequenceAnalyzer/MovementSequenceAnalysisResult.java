package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementSequenceAnalyzer;
/** Combines validation with optional sequence statistics. */
public final class MovementSequenceAnalysisResult {
 private final MovementSequenceValidation validation;private final MovementSequenceStatistics statistics;
 public MovementSequenceAnalysisResult(MovementSequenceValidation validation,MovementSequenceStatistics statistics){this.validation=validation;this.statistics=statistics;}
 public MovementSequenceValidation getValidation(){return validation;}public boolean hasStatistics(){return validation!=null&&validation.isValid()&&statistics!=null;}public MovementSequenceStatistics getStatistics(){return statistics;}
}