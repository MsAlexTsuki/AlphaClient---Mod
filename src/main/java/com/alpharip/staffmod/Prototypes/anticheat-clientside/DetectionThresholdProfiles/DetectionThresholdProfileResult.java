package com.alpharip.staffmod.prototypes.anticheatclientside.detectionthresholdprofiles;
/** Immutable validation and descriptive statistics result. */
public final class DetectionThresholdProfileResult {
 private final DetectionThresholdProfileValidation validation; private final DetectionThresholdProfileStatistics statistics;
 public DetectionThresholdProfileResult(DetectionThresholdProfileValidation validation,DetectionThresholdProfileStatistics statistics){this.validation=validation;this.statistics=statistics;}
 public DetectionThresholdProfileValidation getValidation(){return validation;} public DetectionThresholdProfileStatistics getStatistics(){return statistics;}
 public boolean isValid(){return validation!=null&&validation.isValid();}
}
