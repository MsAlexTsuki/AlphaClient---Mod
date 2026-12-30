package com.alpharip.staffmod.detectioncenter.ruleimporter;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionRuleImporterModule extends DetectionCenterModule {
 private final DetectionRuleImporterValidator validator=new DetectionRuleImporterValidator();
 private final RuleImporterService service=new RuleImporterService();
 private final RuleImporterEngine engine=new RuleImporterEngine();
 public DetectionRuleImporterModule(DetectionCenterBus bus){super("DetectionRuleImporter","rules",bus);}
 public RuleImporterService getService(){return service;}
 public RuleImporterEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}