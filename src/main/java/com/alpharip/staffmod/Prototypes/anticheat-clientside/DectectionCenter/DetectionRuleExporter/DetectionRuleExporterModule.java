package com.alpharip.staffmod.detectioncenter.ruleexporter;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionRuleExporterModule extends DetectionCenterModule {
 private final DetectionRuleExporterValidator validator=new DetectionRuleExporterValidator();
 private final RuleExporterService service=new RuleExporterService();
 private final RuleExporterEngine engine=new RuleExporterEngine();
 public DetectionRuleExporterModule(DetectionCenterBus bus){super("DetectionRuleExporter","rules",bus);}
 public RuleExporterService getService(){return service;}
 public RuleExporterEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}