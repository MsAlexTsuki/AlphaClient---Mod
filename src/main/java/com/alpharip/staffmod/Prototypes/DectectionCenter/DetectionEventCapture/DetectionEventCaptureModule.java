package com.alpharip.staffmod.detectioncenter.eventcapture;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: stores a typed local record and publishes the same accepted input to the shared Detection Center bus. */
public final class DetectionEventCaptureModule extends DetectionCenterModule {
 private final DetectionEventCaptureValidator validator=new DetectionEventCaptureValidator();
 private final EventCaptureService service=new EventCaptureService();
 public DetectionEventCaptureModule(DetectionCenterBus bus){super("DetectionEventCapture","events",bus);}
 public EventCaptureService getService(){return service;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);
  if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);
  return super.publish(type,payload,timestampMillis);
 }
}