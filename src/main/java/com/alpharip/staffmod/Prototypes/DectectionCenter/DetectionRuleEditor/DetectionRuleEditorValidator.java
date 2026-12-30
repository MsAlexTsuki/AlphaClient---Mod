package com.alpharip.staffmod.detectioncenter.ruleeditor;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionRuleEditor service before they enter the shared event stream. */
public final class DetectionRuleEditorValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionRuleEditor: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionRuleEditor: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionRuleEditor: timestamp must be non-negative.");
  return delegate.validate("DetectionRuleEditor",type,timestampMillis,payload);
 }
}