package com.alpharip.staffmod.detectioncenter.cooldown;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionCooldown to the shared Detection Center event bus. */
public final class DetectionCooldownModule extends DetectionCenterModule {
 private final DetectionCooldownValidator validator=new DetectionCooldownValidator();
 public DetectionCooldownModule(DetectionCenterBus bus){super("DetectionCooldown","alerts",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}