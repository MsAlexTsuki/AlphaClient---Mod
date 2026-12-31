package com.alpharip.staffmod.detectioncenter.investigationassistant;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionInvestigationAssistant service before they enter the shared event stream. */
public final class DetectionInvestigationAssistantValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionInvestigationAssistant: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionInvestigationAssistant: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionInvestigationAssistant: timestamp must be non-negative.");
  return delegate.validate("DetectionInvestigationAssistant",type,timestampMillis,payload);
 }
}