package com.alpharip.staffmod.detectioncenter.alertsuppression;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionAlertSuppression service before they enter the shared event stream. */
public final class DetectionAlertSuppressionValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionAlertSuppression: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionAlertSuppression: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionAlertSuppression: timestamp must be non-negative.");
  return delegate.validate("DetectionAlertSuppression",type,timestampMillis,payload);
 }
}