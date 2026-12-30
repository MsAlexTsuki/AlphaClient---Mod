package com.alpharip.staffmod.detectioncenter.benchmarksuite;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Feature-bound validator for DetectionBenchmarkSuite. */
public final class DetectionBenchmarkSuiteValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return delegate.validate("DetectionBenchmarkSuite",type,timestampMillis,payload);}
}