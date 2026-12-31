package com.alpharip.staffmod.detectioncenter.ruletester;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionRuleTesterModule extends DetectionCenterModule {
 private final DetectionRuleTesterValidator validator=new DetectionRuleTesterValidator();
 private final RuleTesterService service=new RuleTesterService();
 private final RuleTesterEngine engine=new RuleTesterEngine();
 public DetectionRuleTesterModule(DetectionCenterBus bus){super("DetectionRuleTester","rules",bus);}
 public RuleTesterService getService(){return service;}
 public RuleTesterEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}