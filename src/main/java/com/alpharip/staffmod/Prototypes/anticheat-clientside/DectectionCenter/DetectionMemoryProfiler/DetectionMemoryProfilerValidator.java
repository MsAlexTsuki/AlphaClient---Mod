package com.alpharip.staffmod.detectioncenter.memoryprofiler;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionMemoryProfiler service before they enter the shared event stream. */
public final class DetectionMemoryProfilerValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionMemoryProfiler: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionMemoryProfiler: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionMemoryProfiler: timestamp must be non-negative.");
  return delegate.validate("DetectionMemoryProfiler",type,timestampMillis,payload);
 }
}