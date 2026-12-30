package com.alpharip.staffmod.detectioncenter.alertescalation;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionAlertEscalation to the shared Detection Center event bus. */
public final class DetectionAlertEscalationModule extends DetectionCenterModule {
 private final DetectionAlertEscalationValidator validator=new DetectionAlertEscalationValidator();
 public DetectionAlertEscalationModule(DetectionCenterBus bus){super("DetectionAlertEscalation","alerts",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}