package com.alpharip.staffmod.detectioncenter.alertcenter;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionAlertCenter service before they enter the shared event stream. */
public final class DetectionAlertCenterValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionAlertCenter: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionAlertCenter: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionAlertCenter: timestamp must be non-negative.");
  return delegate.validate("DetectionAlertCenter",type,timestampMillis,payload);
 }
}