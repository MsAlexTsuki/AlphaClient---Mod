package com.alpharip.staffmod.detectioncenter.alertrouting;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionAlertRouting service before they enter the shared event stream. */
public final class DetectionAlertRoutingValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionAlertRouting: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionAlertRouting: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionAlertRouting: timestamp must be non-negative.");
  return delegate.validate("DetectionAlertRouting",type,timestampMillis,payload);
 }
}