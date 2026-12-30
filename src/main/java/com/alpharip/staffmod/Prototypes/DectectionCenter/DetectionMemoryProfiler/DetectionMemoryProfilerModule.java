package com.alpharip.staffmod.detectioncenter.memoryprofiler;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionMemoryProfiler to the shared Detection Center event bus. */
public final class DetectionMemoryProfilerModule extends DetectionCenterModule {
 private final DetectionMemoryProfilerValidator validator=new DetectionMemoryProfilerValidator();
 public DetectionMemoryProfilerModule(DetectionCenterBus bus){super("DetectionMemoryProfiler","performance",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}