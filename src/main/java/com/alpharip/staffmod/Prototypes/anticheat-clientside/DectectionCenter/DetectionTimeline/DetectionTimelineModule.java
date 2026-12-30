package com.alpharip.staffmod.detectioncenter.timeline;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionTimelineModule extends DetectionCenterModule {
 private final DetectionTimelineValidator validator=new DetectionTimelineValidator();
 private final TimelineService service=new TimelineService();
 private final TimelineEngine engine=new TimelineEngine();
 public DetectionTimelineModule(DetectionCenterBus bus){super("DetectionTimeline","visualization",bus);}
 public TimelineService getService(){return service;}
 public TimelineEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}