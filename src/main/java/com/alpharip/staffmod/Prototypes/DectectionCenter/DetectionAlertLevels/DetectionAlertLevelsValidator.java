package com.alpharip.staffmod.detectioncenter.alertlevels;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionAlertLevels service before they enter the shared event stream. */
public final class DetectionAlertLevelsValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionAlertLevels: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionAlertLevels: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionAlertLevels: timestamp must be non-negative.");
  return delegate.validate("DetectionAlertLevels",type,timestampMillis,payload);
 }
}