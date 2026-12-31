package com.alpharip.staffmod.detectioncenter.cpuprofiler;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionCPUProfiler service before they enter the shared event stream. */
public final class DetectionCPUProfilerValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionCPUProfiler: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionCPUProfiler: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionCPUProfiler: timestamp must be non-negative.");
  return delegate.validate("DetectionCPUProfiler",type,timestampMillis,payload);
 }
}