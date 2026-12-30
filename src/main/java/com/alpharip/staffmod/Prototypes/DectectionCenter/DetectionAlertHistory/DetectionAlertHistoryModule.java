package com.alpharip.staffmod.detectioncenter.alerthistory;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionAlertHistory to the shared Detection Center event bus. */
public final class DetectionAlertHistoryModule extends DetectionCenterModule {
 private final DetectionAlertHistoryValidator validator=new DetectionAlertHistoryValidator();
 public DetectionAlertHistoryModule(DetectionCenterBus bus){super("DetectionAlertHistory","alerts",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}