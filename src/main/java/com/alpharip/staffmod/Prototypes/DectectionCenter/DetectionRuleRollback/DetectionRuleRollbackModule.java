package com.alpharip.staffmod.detectioncenter.rulerollback;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionRuleRollback to the shared Detection Center event bus. */
public final class DetectionRuleRollbackModule extends DetectionCenterModule {
 private final DetectionRuleRollbackValidator validator=new DetectionRuleRollbackValidator();
 public DetectionRuleRollbackModule(DetectionCenterBus bus){super("DetectionRuleRollback","rules",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}