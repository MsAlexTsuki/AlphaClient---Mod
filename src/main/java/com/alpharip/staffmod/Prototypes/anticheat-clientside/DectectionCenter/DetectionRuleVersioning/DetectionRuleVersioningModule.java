package com.alpharip.staffmod.detectioncenter.ruleversioning;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionRuleVersioningModule extends DetectionCenterModule {
 private final DetectionRuleVersioningValidator validator=new DetectionRuleVersioningValidator();
 private final RuleVersioningService service=new RuleVersioningService();
 private final RuleVersioningEngine engine=new RuleVersioningEngine();
 public DetectionRuleVersioningModule(DetectionCenterBus bus){super("DetectionRuleVersioning","rules",bus);}
 public RuleVersioningService getService(){return service;}
 public RuleVersioningEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}