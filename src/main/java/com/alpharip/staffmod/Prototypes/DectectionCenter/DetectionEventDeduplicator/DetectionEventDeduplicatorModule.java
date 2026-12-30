package com.alpharip.staffmod.detectioncenter.eventdeduplicator;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionEventDeduplicator to the shared Detection Center event bus. */
public final class DetectionEventDeduplicatorModule extends DetectionCenterModule {
 private final DetectionEventDeduplicatorValidator validator=new DetectionEventDeduplicatorValidator();
 public DetectionEventDeduplicatorModule(DetectionCenterBus bus){super("DetectionEventDeduplicator","events",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}