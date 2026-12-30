package com.alpharip.staffmod.detectioncenter.ruletester;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: stores a typed local record and publishes the same accepted input to the shared Detection Center bus. */
public final class DetectionRuleTesterModule extends DetectionCenterModule {
 private final DetectionRuleTesterValidator validator=new DetectionRuleTesterValidator();
 private final RuleTesterService service=new RuleTesterService();
 public DetectionRuleTesterModule(DetectionCenterBus bus){super("DetectionRuleTester","rules",bus);}
 public RuleTesterService getService(){return service;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);
  if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);
  return super.publish(type,payload,timestampMillis);
 }
}