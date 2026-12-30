package com.alpharip.staffmod.detectioncenter.performanceprofiler;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionPerformanceProfiler to the shared Detection Center event bus. */
public final class DetectionPerformanceProfilerModule extends DetectionCenterModule {
 private final DetectionPerformanceProfilerValidator validator=new DetectionPerformanceProfilerValidator();
 public DetectionPerformanceProfilerModule(DetectionCenterBus bus){super("DetectionPerformanceProfiler","performance",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}