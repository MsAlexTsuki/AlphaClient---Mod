package com.alpharip.staffmod.staffops.ideas;
public final class LiquidMovementAnalysisResult {
 private final LiquidMovementValidation validation;private final LiquidMovementStatistics statistics;
 public LiquidMovementAnalysisResult(LiquidMovementValidation validation,LiquidMovementStatistics statistics){this.validation=validation;this.statistics=statistics;}
 public LiquidMovementValidation getValidation(){return validation;} public LiquidMovementStatistics getStatistics(){return statistics;} public boolean isValid(){return validation!=null&&validation.isValid();}
}