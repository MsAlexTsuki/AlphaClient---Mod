package com.alpharip.staffmod.detectioncenter.profiles;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionProfiles to the shared Detection Center event bus. */
public final class DetectionProfilesModule extends DetectionCenterModule {
 private final DetectionProfilesValidator validator=new DetectionProfilesValidator();
 public DetectionProfilesModule(DetectionCenterBus bus){super("DetectionProfiles","configuration",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}