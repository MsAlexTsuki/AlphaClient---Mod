package com.alpharip.staffmod.detectioncenter.benchmarksuite;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionBenchmarkSuite to the shared Detection Center event bus. */
public final class DetectionBenchmarkSuiteModule extends DetectionCenterModule {
 private final DetectionBenchmarkSuiteValidator validator=new DetectionBenchmarkSuiteValidator();
 public DetectionBenchmarkSuiteModule(DetectionCenterBus bus){super("DetectionBenchmarkSuite","performance",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}