package com.alpharip.staffmod.detectioncenter.alertcomparison;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionAlertComparison to the shared Detection Center event bus. */
public final class DetectionAlertComparisonModule extends DetectionCenterModule {
 private final DetectionAlertComparisonValidator validator=new DetectionAlertComparisonValidator();
 public DetectionAlertComparisonModule(DetectionCenterBus bus){super("DetectionAlertComparison","alerts",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}