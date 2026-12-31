package com.alpharip.staffmod.detectioncenter.ruleversioning;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionRuleVersioning service before they enter the shared event stream. */
public final class DetectionRuleVersioningValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionRuleVersioning: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionRuleVersioning: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionRuleVersioning: timestamp must be non-negative.");
  return delegate.validate("DetectionRuleVersioning",type,timestampMillis,payload);
 }
}