package com.alpharip.staffmod.detectioncenter.alertsearch;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionAlertSearch to the shared Detection Center event bus. */
public final class DetectionAlertSearchModule extends DetectionCenterModule {
 private final DetectionAlertSearchValidator validator=new DetectionAlertSearchValidator();
 public DetectionAlertSearchModule(DetectionCenterBus bus){super("DetectionAlertSearch","alerts",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}