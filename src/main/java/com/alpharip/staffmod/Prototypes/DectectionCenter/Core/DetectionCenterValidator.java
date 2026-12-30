package com.alpharip.staffmod.detectioncenter.core;
public final class DetectionCenterValidator {
 public DetectionCenterValidationResult validate(String moduleId,String type,long timestamp,String payload){
  if(blank(moduleId))return DetectionCenterValidationResult.rejected("Module ID is required.");
  if(blank(type))return DetectionCenterValidationResult.rejected("Event type is required.");
  if(timestamp<0L)return DetectionCenterValidationResult.rejected("Timestamp must be non-negative.");
  if(payload==null)return DetectionCenterValidationResult.rejected("Payload is required.");
  return DetectionCenterValidationResult.accepted();
 }
 private boolean blank(String s){return s==null||s.trim().isEmpty();}
}