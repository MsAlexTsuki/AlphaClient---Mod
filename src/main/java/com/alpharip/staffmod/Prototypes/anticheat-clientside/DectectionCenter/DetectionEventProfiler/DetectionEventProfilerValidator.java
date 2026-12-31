package com.alpharip.staffmod.detectioncenter.eventprofiler;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionEventProfiler service before they enter the shared event stream. */
public final class DetectionEventProfilerValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionEventProfiler: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionEventProfiler: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionEventProfiler: timestamp must be non-negative.");
  return delegate.validate("DetectionEventProfiler",type,timestampMillis,payload);
 }
}