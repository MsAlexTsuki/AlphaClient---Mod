package com.alpharip.staffmod.detectioncenter.cpuprofiler;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionCPUProfiler to the shared Detection Center event bus. */
public final class DetectionCPUProfilerModule extends DetectionCenterModule {
 private final DetectionCPUProfilerValidator validator=new DetectionCPUProfilerValidator();
 public DetectionCPUProfilerModule(DetectionCenterBus bus){super("DetectionCPUProfiler","performance",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}