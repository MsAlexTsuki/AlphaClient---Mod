package com.alpharip.staffmod.detectioncenter.alertescalation;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionAlertEscalation service before they enter the shared event stream. */
public final class DetectionAlertEscalationValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionAlertEscalation: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionAlertEscalation: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionAlertEscalation: timestamp must be non-negative.");
  return delegate.validate("DetectionAlertEscalation",type,timestampMillis,payload);
 }
}