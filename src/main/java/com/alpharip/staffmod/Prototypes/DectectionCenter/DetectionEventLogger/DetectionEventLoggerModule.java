package com.alpharip.staffmod.detectioncenter.eventlogger;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionEventLogger to the shared Detection Center event bus. */
public final class DetectionEventLoggerModule extends DetectionCenterModule {
 private final DetectionEventLoggerValidator validator=new DetectionEventLoggerValidator();
 public DetectionEventLoggerModule(DetectionCenterBus bus){super("DetectionEventLogger","events",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}