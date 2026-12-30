package com.alpharip.staffmod.detectioncenter.debuggraph;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionDebugGraph to the shared Detection Center event bus. */
public final class DetectionDebugGraphModule extends DetectionCenterModule {
 private final DetectionDebugGraphValidator validator=new DetectionDebugGraphValidator();
 public DetectionDebugGraphModule(DetectionCenterBus bus){super("DetectionDebugGraph","debugging",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}