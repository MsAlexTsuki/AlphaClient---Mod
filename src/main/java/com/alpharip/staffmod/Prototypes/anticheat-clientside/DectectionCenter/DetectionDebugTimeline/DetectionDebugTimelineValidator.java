package com.alpharip.staffmod.detectioncenter.debugtimeline;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionDebugTimeline service before they enter the shared event stream. */
public final class DetectionDebugTimelineValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionDebugTimeline: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionDebugTimeline: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionDebugTimeline: timestamp must be non-negative.");
  return delegate.validate("DetectionDebugTimeline",type,timestampMillis,payload);
 }
}