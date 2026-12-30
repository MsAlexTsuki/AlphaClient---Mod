package com.alpharip.staffmod.detectioncenter.blacklist;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionBlacklist to the shared Detection Center event bus. */
public final class DetectionBlacklistModule extends DetectionCenterModule {
 private final DetectionBlacklistValidator validator=new DetectionBlacklistValidator();
 public DetectionBlacklistModule(DetectionCenterBus bus){super("DetectionBlacklist","policy",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}