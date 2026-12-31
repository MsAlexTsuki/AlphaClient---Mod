package com.alpharip.staffmod.staffops.ideas;

/** Immutable validation and optional descriptive statistics result. */
public final class JumpAnalysisResult {
 private final JumpValidation validation;private final JumpStatistics statistics;
 public JumpAnalysisResult(JumpValidation validation,JumpStatistics statistics){this.validation=validation;this.statistics=statistics;}
 public JumpValidation getValidation(){return validation;}public JumpStatistics getStatistics(){return statistics;}public boolean isValid(){return validation!=null&&validation.isValid();}public boolean hasStatistics(){return statistics!=null;}
}
