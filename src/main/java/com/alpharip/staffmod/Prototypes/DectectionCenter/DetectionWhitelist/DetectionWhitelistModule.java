package com.alpharip.staffmod.detectioncenter.whitelist;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionWhitelistModule extends DetectionCenterModule {
 private final DetectionWhitelistValidator validator=new DetectionWhitelistValidator();
 private final WhitelistService service=new WhitelistService();
 private final WhitelistEngine engine=new WhitelistEngine();
 public DetectionWhitelistModule(DetectionCenterBus bus){super("DetectionWhitelist","policy",bus);}
 public WhitelistService getService(){return service;}
 public WhitelistEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}