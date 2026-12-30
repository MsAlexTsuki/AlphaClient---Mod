package com.alpharip.staffmod.detectioncenter.investigationassistant;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Feature-bound validator for DetectionInvestigationAssistant. */
public final class DetectionInvestigationAssistantValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return delegate.validate("DetectionInvestigationAssistant",type,timestampMillis,payload);}
}