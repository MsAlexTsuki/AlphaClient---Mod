package com.alpharip.staffmod.detectioncenter.eventdeduplicator;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: stores a typed local record and publishes the same accepted input to the shared Detection Center bus. */
public final class DetectionEventDeduplicatorModule extends DetectionCenterModule {
 private final DetectionEventDeduplicatorValidator validator=new DetectionEventDeduplicatorValidator();
 private final EventDeduplicatorService service=new EventDeduplicatorService();
 public DetectionEventDeduplicatorModule(DetectionCenterBus bus){super("DetectionEventDeduplicator","events",bus);}
 public EventDeduplicatorService getService(){return service;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);
  if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);
  return super.publish(type,payload,timestampMillis);
 }
}