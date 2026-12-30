package com.alpharip.staffmod.detectioncenter.ruleprofiles;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionRuleProfiles to the shared Detection Center event bus. */
public final class DetectionRuleProfilesModule extends DetectionCenterModule {
 private final DetectionRuleProfilesValidator validator=new DetectionRuleProfilesValidator();
 public DetectionRuleProfilesModule(DetectionCenterBus bus){super("DetectionRuleProfiles","rules",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}