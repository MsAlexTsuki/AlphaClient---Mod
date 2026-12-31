package com.alpharip.staffmod.Prototypes.anticheat_clientside.NoFallAnalyzer;
/** Validation and optional aggregate statistics for a snapshot. */
public final class NoFallAnalysisResult {
 private final NoFallValidation validation;private final NoFallStatistics statistics;
 public NoFallAnalysisResult(NoFallValidation validation,NoFallStatistics statistics){this.validation=validation;this.statistics=statistics;}
 public NoFallValidation getValidation(){return validation;}public boolean hasStatistics(){return validation!=null&&validation.isValid()&&statistics!=null;}public NoFallStatistics getStatistics(){return statistics;}
}