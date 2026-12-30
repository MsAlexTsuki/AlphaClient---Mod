package com.alpharip.staffmod.detectioncenter.ruleexporter;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionRuleExporter to the shared Detection Center event bus. */
public final class DetectionRuleExporterModule extends DetectionCenterModule {
 private final DetectionRuleExporterValidator validator=new DetectionRuleExporterValidator();
 public DetectionRuleExporterModule(DetectionCenterBus bus){super("DetectionRuleExporter","rules",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}