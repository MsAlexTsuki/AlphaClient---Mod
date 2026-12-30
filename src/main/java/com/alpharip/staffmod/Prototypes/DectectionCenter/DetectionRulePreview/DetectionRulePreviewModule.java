package com.alpharip.staffmod.detectioncenter.rulepreview;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionRulePreviewModule extends DetectionCenterModule {
 private final DetectionRulePreviewValidator validator=new DetectionRulePreviewValidator();
 private final RulePreviewService service=new RulePreviewService();
 private final RulePreviewEngine engine=new RulePreviewEngine();
 public DetectionRulePreviewModule(DetectionCenterBus bus){super("DetectionRulePreview","rules",bus);}
 public RulePreviewService getService(){return service;}
 public RulePreviewEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}