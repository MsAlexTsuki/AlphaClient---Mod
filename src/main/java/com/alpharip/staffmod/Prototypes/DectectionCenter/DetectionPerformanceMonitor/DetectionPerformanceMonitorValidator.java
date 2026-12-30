package com.alpharip.staffmod.detectioncenter.performancemonitor;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Feature-bound validator for DetectionPerformanceMonitor. */
public final class DetectionPerformanceMonitorValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return delegate.validate("DetectionPerformanceMonitor",type,timestampMillis,payload);}
}