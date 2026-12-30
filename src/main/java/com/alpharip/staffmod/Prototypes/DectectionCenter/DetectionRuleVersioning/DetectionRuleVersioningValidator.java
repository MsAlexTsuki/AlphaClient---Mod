package com.alpharip.staffmod.detectioncenter.ruleversioning;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Feature-bound validator for DetectionRuleVersioning. */
public final class DetectionRuleVersioningValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return delegate.validate("DetectionRuleVersioning",type,timestampMillis,payload);}
}