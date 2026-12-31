package com.alpharip.staffmod.detectioncenter.eventcapture;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionEventCapture service before they enter the shared event stream. */
public final class DetectionEventCaptureValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionEventCapture: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionEventCapture: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionEventCapture: timestamp must be non-negative.");
  return delegate.validate("DetectionEventCapture",type,timestampMillis,payload);
 }
}