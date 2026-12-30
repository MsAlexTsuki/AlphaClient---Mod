package com.alpharip.staffmod.detectioncenter.performanceprofiler;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Feature-bound validator for DetectionPerformanceProfiler. */
public final class DetectionPerformanceProfilerValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return delegate.validate("DetectionPerformanceProfiler",type,timestampMillis,payload);}
}