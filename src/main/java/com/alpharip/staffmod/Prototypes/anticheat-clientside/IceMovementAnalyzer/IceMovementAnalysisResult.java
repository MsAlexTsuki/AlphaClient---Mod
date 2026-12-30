package com.alpharip.staffmod.prototypes.anticheatclientside.icemovementanalyzer;
/** Immutable validation and optional descriptive statistics. */
public final class IceMovementAnalysisResult {
 private final IceMovementValidation validation;private final IceMovementStatistics statistics;
 public IceMovementAnalysisResult(IceMovementValidation validation,IceMovementStatistics statistics){this.validation=validation;this.statistics=statistics;}
 public IceMovementValidation getValidation(){return validation;}public IceMovementStatistics getStatistics(){return statistics;}public boolean isValid(){return validation!=null&&validation.isValid()&&statistics!=null;}
}