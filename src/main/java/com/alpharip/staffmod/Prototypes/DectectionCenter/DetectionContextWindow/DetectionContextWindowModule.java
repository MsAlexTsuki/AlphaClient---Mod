package com.alpharip.staffmod.detectioncenter.contextwindow;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionContextWindow to the shared Detection Center event bus. */
public final class DetectionContextWindowModule extends DetectionCenterModule {
 private final DetectionContextWindowValidator validator=new DetectionContextWindowValidator();
 public DetectionContextWindowModule(DetectionCenterBus bus){super("DetectionContextWindow","context",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}