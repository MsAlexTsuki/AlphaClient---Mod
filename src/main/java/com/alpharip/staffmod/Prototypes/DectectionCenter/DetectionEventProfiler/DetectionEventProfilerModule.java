package com.alpharip.staffmod.detectioncenter.eventprofiler;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionEventProfiler to the shared Detection Center event bus. */
public final class DetectionEventProfilerModule extends DetectionCenterModule {
 private final DetectionEventProfilerValidator validator=new DetectionEventProfilerValidator();
 public DetectionEventProfilerModule(DetectionCenterBus bus){super("DetectionEventProfiler","performance",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}