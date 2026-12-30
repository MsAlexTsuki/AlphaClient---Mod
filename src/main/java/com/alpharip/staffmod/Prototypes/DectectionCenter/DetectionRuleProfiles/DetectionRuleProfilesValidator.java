package com.alpharip.staffmod.detectioncenter.ruleprofiles;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionRuleProfiles service before they enter the shared event stream. */
public final class DetectionRuleProfilesValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionRuleProfiles: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionRuleProfiles: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionRuleProfiles: timestamp must be non-negative.");
  return delegate.validate("DetectionRuleProfiles",type,timestampMillis,payload);
 }
}