package com.alpharip.staffmod.detectioncenter.performancemonitor;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionPerformanceMonitor service before they enter the shared event stream. */
public final class DetectionPerformanceMonitorValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionPerformanceMonitor: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionPerformanceMonitor: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionPerformanceMonitor: timestamp must be non-negative.");
  return delegate.validate("DetectionPerformanceMonitor",type,timestampMillis,payload);
 }
}