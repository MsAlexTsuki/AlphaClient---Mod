package com.alpharip.staffmod.detectioncenter.alertescalation;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Feature-bound validator for DetectionAlertEscalation. */
public final class DetectionAlertEscalationValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return delegate.validate("DetectionAlertEscalation",type,timestampMillis,payload);}
}