package com.alpharip.staffmod.detectioncenter.performanceprofiler;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionPerformanceProfiler service before they enter the shared event stream. */
public final class DetectionPerformanceProfilerValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionPerformanceProfiler: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionPerformanceProfiler: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionPerformanceProfiler: timestamp must be non-negative.");
  return delegate.validate("DetectionPerformanceProfiler",type,timestampMillis,payload);
 }
}