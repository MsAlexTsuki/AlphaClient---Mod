package com.alpharip.staffmod.detectioncenter.ruleimporter;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionRuleImporter service before they enter the shared event stream. */
public final class DetectionRuleImporterValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionRuleImporter: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionRuleImporter: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionRuleImporter: timestamp must be non-negative.");
  return delegate.validate("DetectionRuleImporter",type,timestampMillis,payload);
 }
}