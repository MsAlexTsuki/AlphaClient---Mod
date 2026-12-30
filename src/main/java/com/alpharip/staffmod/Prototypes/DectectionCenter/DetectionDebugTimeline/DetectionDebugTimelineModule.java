package com.alpharip.staffmod.detectioncenter.debugtimeline;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionDebugTimeline to the shared Detection Center event bus. */
public final class DetectionDebugTimelineModule extends DetectionCenterModule {
 private final DetectionDebugTimelineValidator validator=new DetectionDebugTimelineValidator();
 public DetectionDebugTimelineModule(DetectionCenterBus bus){super("DetectionDebugTimeline","debugging",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}