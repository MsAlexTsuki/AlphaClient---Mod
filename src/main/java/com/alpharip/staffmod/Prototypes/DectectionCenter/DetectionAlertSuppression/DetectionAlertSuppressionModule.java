package com.alpharip.staffmod.detectioncenter.alertsuppression;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionAlertSuppression to the shared Detection Center event bus. */
public final class DetectionAlertSuppressionModule extends DetectionCenterModule {
 private final DetectionAlertSuppressionValidator validator=new DetectionAlertSuppressionValidator();
 public DetectionAlertSuppressionModule(DetectionCenterBus bus){super("DetectionAlertSuppression","alerts",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}