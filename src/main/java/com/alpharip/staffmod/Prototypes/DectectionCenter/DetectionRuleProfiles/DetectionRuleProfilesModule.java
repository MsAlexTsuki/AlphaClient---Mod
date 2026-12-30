package com.alpharip.staffmod.detectioncenter.ruleprofiles;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: stores a typed local record and publishes the same accepted input to the shared Detection Center bus. */
public final class DetectionRuleProfilesModule extends DetectionCenterModule {
 private final DetectionRuleProfilesValidator validator=new DetectionRuleProfilesValidator();
 private final RuleProfilesService service=new RuleProfilesService();
 public DetectionRuleProfilesModule(DetectionCenterBus bus){super("DetectionRuleProfiles","rules",bus);}
 public RuleProfilesService getService(){return service;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);
  if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);
  return super.publish(type,payload,timestampMillis);
 }
}