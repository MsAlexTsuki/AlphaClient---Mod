package com.alpharip.staffmod.detectioncenter.rulerollback;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionRuleRollbackModule extends DetectionCenterModule {
 private final DetectionRuleRollbackValidator validator=new DetectionRuleRollbackValidator();
 private final RuleRollbackService service=new RuleRollbackService();
 private final RuleRollbackEngine engine=new RuleRollbackEngine();
 public DetectionRuleRollbackModule(DetectionCenterBus bus){super("DetectionRuleRollback","rules",bus);}
 public RuleRollbackService getService(){return service;}
 public RuleRollbackEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}