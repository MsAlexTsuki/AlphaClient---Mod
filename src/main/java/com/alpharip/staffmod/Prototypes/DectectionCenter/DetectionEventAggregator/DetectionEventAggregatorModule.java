package com.alpharip.staffmod.detectioncenter.eventaggregator;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: stores a typed local record and publishes the same accepted input to the shared Detection Center bus. */
public final class DetectionEventAggregatorModule extends DetectionCenterModule {
 private final DetectionEventAggregatorValidator validator=new DetectionEventAggregatorValidator();
 private final EventAggregatorService service=new EventAggregatorService();
 public DetectionEventAggregatorModule(DetectionCenterBus bus){super("DetectionEventAggregator","events",bus);}
 public EventAggregatorService getService(){return service;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);
  if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);
  return super.publish(type,payload,timestampMillis);
 }
}