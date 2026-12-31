package com.alpharip.staffmod.prototypes.anticheatclientside.hitdelayindicator;
public final class HitDelayAnalysisResult {
 private final HitDelayValidation validation;private final HitDelayStatistics statistics;
 public HitDelayAnalysisResult(HitDelayValidation validation,HitDelayStatistics statistics){this.validation=validation;this.statistics=statistics;}
 public HitDelayValidation getValidation(){return validation;}public HitDelayStatistics getStatistics(){return statistics;}public boolean isValid(){return validation!=null&&validation.isValid()&&statistics!=null;}
}