package com.alpharip.staffmod.detectioncenter.rulepreview;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionRulePreview service before they enter the shared event stream. */
public final class DetectionRulePreviewValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionRulePreview: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionRulePreview: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionRulePreview: timestamp must be non-negative.");
  return delegate.validate("DetectionRulePreview",type,timestampMillis,payload);
 }
}