package com.alpharip.staffmod.detectioncenter.ruleversioning;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionRuleVersioning to the shared Detection Center event bus. */
public final class DetectionRuleVersioningModule extends DetectionCenterModule {
 private final DetectionRuleVersioningValidator validator=new DetectionRuleVersioningValidator();
 public DetectionRuleVersioningModule(DetectionCenterBus bus){super("DetectionRuleVersioning","rules",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}