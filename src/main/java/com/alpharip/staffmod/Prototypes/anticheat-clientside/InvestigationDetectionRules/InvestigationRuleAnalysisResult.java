package com.alpharip.staffmod.staffops.ideas;

/** Validation and optional descriptive statistics for a rule snapshot. */
public final class InvestigationRuleAnalysisResult {
 private final InvestigationRuleValidation validation; private final InvestigationRuleStatistics statistics;
 public InvestigationRuleAnalysisResult(InvestigationRuleValidation validation,InvestigationRuleStatistics statistics){this.validation=validation;this.statistics=statistics;}
 public InvestigationRuleValidation getValidation(){return validation;} public InvestigationRuleStatistics getStatistics(){return statistics;}
 public boolean isValid(){return validation!=null&&validation.isValid();} public boolean hasStatistics(){return statistics!=null;}
}
