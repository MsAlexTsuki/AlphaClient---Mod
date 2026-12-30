package com.alpharip.staffmod.detectioncenter.alertcomparison;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Feature-bound validator for DetectionAlertComparison. */
public final class DetectionAlertComparisonValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return delegate.validate("DetectionAlertComparison",type,timestampMillis,payload);}
}