package com.alpharip.staffmod.detectioncenter.blacklist;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionBlacklistModule extends DetectionCenterModule {
 private final DetectionBlacklistValidator validator=new DetectionBlacklistValidator();
 private final BlacklistService service=new BlacklistService();
 private final BlacklistEngine engine=new BlacklistEngine();
 public DetectionBlacklistModule(DetectionCenterBus bus){super("DetectionBlacklist","policy",bus);}
 public BlacklistService getService(){return service;}
 public BlacklistEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}