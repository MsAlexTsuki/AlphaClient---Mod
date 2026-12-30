package com.alpharip.staffmod.staffops.ideas;

/** Immutable validation and optional statistics outcome. */
public final class KnockbackMovementAnalysisResult {private final KnockbackMovementValidation validation;private final KnockbackMovementStatistics statistics;
 public KnockbackMovementAnalysisResult(KnockbackMovementValidation validation,KnockbackMovementStatistics statistics){this.validation=validation;this.statistics=statistics;}
 public KnockbackMovementValidation getValidation(){return validation;}public KnockbackMovementStatistics getStatistics(){return statistics;}public boolean isValid(){return validation!=null&&validation.isValid();}public boolean hasStatistics(){return statistics!=null;}
}
