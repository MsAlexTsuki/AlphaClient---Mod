package com.alpharip.staffmod.detectioncenter.timeline;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionTimeline service before they enter the shared event stream. */
public final class DetectionTimelineValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionTimeline: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionTimeline: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionTimeline: timestamp must be non-negative.");
  return delegate.validate("DetectionTimeline",type,timestampMillis,payload);
 }
}