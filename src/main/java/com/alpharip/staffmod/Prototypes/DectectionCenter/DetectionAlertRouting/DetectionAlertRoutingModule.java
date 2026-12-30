package com.alpharip.staffmod.detectioncenter.alertrouting;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionAlertRouting to the shared Detection Center event bus. */
public final class DetectionAlertRoutingModule extends DetectionCenterModule {
 private final DetectionAlertRoutingValidator validator=new DetectionAlertRoutingValidator();
 public DetectionAlertRoutingModule(DetectionCenterBus bus){super("DetectionAlertRouting","alerts",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}