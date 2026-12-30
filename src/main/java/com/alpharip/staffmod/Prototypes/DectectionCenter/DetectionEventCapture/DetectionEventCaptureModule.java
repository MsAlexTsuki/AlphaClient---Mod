package com.alpharip.staffmod.detectioncenter.eventcapture;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionEventCaptureModule extends DetectionCenterModule {
 private final DetectionEventCaptureValidator validator=new DetectionEventCaptureValidator();
 private final EventCaptureService service=new EventCaptureService();
 private final EventCaptureEngine engine=new EventCaptureEngine();
 public DetectionEventCaptureModule(DetectionCenterBus bus){super("DetectionEventCapture","events",bus);}
 public EventCaptureService getService(){return service;}
 public EventCaptureEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}