package com.alpharip.staffmod.detectioncenter.ruleimporter;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionRuleImporter to the shared Detection Center event bus. */
public final class DetectionRuleImporterModule extends DetectionCenterModule {
 private final DetectionRuleImporterValidator validator=new DetectionRuleImporterValidator();
 public DetectionRuleImporterModule(DetectionCenterBus bus){super("DetectionRuleImporter","rules",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}