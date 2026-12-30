package com.alpharip.staffmod.detectioncenter.ignorelist;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionIgnoreListModule extends DetectionCenterModule {
 private final DetectionIgnoreListValidator validator=new DetectionIgnoreListValidator();
 private final IgnoreListService service=new IgnoreListService();
 private final IgnoreListEngine engine=new IgnoreListEngine();
 public DetectionIgnoreListModule(DetectionCenterBus bus){super("DetectionIgnoreList","policy",bus);}
 public IgnoreListService getService(){return service;}
 public IgnoreListEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}