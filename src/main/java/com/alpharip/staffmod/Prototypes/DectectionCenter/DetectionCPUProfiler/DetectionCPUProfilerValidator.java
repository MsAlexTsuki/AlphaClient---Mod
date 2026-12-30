package com.alpharip.staffmod.detectioncenter.cpuprofiler;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Feature-bound validator for DetectionCPUProfiler. */
public final class DetectionCPUProfilerValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return delegate.validate("DetectionCPUProfiler",type,timestampMillis,payload);}
}