package com.alpharip.staffmod.detectioncenter.alertcenter;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionAlertCenter to the shared Detection Center event bus. */
public final class DetectionAlertCenterModule extends DetectionCenterModule {
 private final DetectionAlertCenterValidator validator=new DetectionAlertCenterValidator();
 public DetectionAlertCenterModule(DetectionCenterBus bus){super("DetectionAlertCenter","alerts",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}