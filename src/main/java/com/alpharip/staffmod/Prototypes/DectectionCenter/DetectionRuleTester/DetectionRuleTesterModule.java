package com.alpharip.staffmod.detectioncenter.ruletester;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionRuleTester to the shared Detection Center event bus. */
public final class DetectionRuleTesterModule extends DetectionCenterModule {
 private final DetectionRuleTesterValidator validator=new DetectionRuleTesterValidator();
 public DetectionRuleTesterModule(DetectionCenterBus bus){super("DetectionRuleTester","rules",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}