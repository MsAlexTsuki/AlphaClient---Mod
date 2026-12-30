package com.alpharip.staffmod.detectioncenter.cooldown;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionCooldownModule extends DetectionCenterModule {
 private final DetectionCooldownValidator validator=new DetectionCooldownValidator();
 private final CooldownService service=new CooldownService();
 private final CooldownEngine engine=new CooldownEngine();
 public DetectionCooldownModule(DetectionCenterBus bus){super("DetectionCooldown","alerts",bus);}
 public CooldownService getService(){return service;}
 public CooldownEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}