package com.alpharip.staffmod.detectioncenter.timeline;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionTimeline to the shared Detection Center event bus. */
public final class DetectionTimelineModule extends DetectionCenterModule {
 private final DetectionTimelineValidator validator=new DetectionTimelineValidator();
 public DetectionTimelineModule(DetectionCenterBus bus){super("DetectionTimeline","visualization",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}