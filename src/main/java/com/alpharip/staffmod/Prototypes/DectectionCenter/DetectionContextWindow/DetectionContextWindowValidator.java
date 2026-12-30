package com.alpharip.staffmod.detectioncenter.contextwindow;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionContextWindow service before they enter the shared event stream. */
public final class DetectionContextWindowValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionContextWindow: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionContextWindow: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionContextWindow: timestamp must be non-negative.");
  return delegate.validate("DetectionContextWindow",type,timestampMillis,payload);
 }
}