package com.alpharip.staffmod.detectioncenter.eventdeduplicator;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionEventDeduplicatorModule extends DetectionCenterModule {
 private final DetectionEventDeduplicatorValidator validator=new DetectionEventDeduplicatorValidator();
 private final EventDeduplicatorService service=new EventDeduplicatorService();
 private final EventDeduplicatorEngine engine=new EventDeduplicatorEngine();
 public DetectionEventDeduplicatorModule(DetectionCenterBus bus){super("DetectionEventDeduplicator","events",bus);}
 public EventDeduplicatorService getService(){return service;}
 public EventDeduplicatorEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}