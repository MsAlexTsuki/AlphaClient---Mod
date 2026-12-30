package com.alpharip.staffmod.detectioncenter.whitelist;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionWhitelist to the shared Detection Center event bus. */
public final class DetectionWhitelistModule extends DetectionCenterModule {
 private final DetectionWhitelistValidator validator=new DetectionWhitelistValidator();
 public DetectionWhitelistModule(DetectionCenterBus bus){super("DetectionWhitelist","policy",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}