package com.alpharip.staffmod.staffops.ideas;

/** Immutable validation and optional statistics outcome. */
public final class KnockbackAnalysisResult {private final KnockbackValidation validation;private final KnockbackStatistics statistics;
 public KnockbackAnalysisResult(KnockbackValidation validation,KnockbackStatistics statistics){this.validation=validation;this.statistics=statistics;}
 public KnockbackValidation getValidation(){return validation;}public KnockbackStatistics getStatistics(){return statistics;}public boolean isValid(){return validation!=null&&validation.isValid();}public boolean hasStatistics(){return statistics!=null;}
}
