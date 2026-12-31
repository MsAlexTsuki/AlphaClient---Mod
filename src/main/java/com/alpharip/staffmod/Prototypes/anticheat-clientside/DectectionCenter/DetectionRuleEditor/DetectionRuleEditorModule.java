package com.alpharip.staffmod.detectioncenter.ruleeditor;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionRuleEditorModule extends DetectionCenterModule {
 private final DetectionRuleEditorValidator validator=new DetectionRuleEditorValidator();
 private final RuleEditorService service=new RuleEditorService();
 private final RuleEditorEngine engine=new RuleEditorEngine();
 public DetectionRuleEditorModule(DetectionCenterBus bus){super("DetectionRuleEditor","rules",bus);}
 public RuleEditorService getService(){return service;}
 public RuleEditorEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}