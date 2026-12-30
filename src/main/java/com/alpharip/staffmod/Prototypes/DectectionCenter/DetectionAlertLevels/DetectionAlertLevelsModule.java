package com.alpharip.staffmod.detectioncenter.alertlevels;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionAlertLevels to the shared Detection Center event bus. */
public final class DetectionAlertLevelsModule extends DetectionCenterModule {
 private final DetectionAlertLevelsValidator validator=new DetectionAlertLevelsValidator();
 public DetectionAlertLevelsModule(DetectionCenterBus bus){super("DetectionAlertLevels","alerts",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}