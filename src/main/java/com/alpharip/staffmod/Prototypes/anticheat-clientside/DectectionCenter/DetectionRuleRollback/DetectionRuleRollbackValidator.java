package com.alpharip.staffmod.detectioncenter.rulerollback;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionRuleRollback service before they enter the shared event stream. */
public final class DetectionRuleRollbackValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionRuleRollback: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionRuleRollback: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionRuleRollback: timestamp must be non-negative.");
  return delegate.validate("DetectionRuleRollback",type,timestampMillis,payload);
 }
}