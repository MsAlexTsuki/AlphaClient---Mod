package com.alpharip.staffmod.detectioncenter.debugtimeline;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionDebugTimelineModule extends DetectionCenterModule {
 private final DetectionDebugTimelineValidator validator=new DetectionDebugTimelineValidator();
 private final DebugTimelineService service=new DebugTimelineService();
 private final DebugTimelineEngine engine=new DebugTimelineEngine();
 public DetectionDebugTimelineModule(DetectionCenterBus bus){super("DetectionDebugTimeline","debugging",bus);}
 public DebugTimelineService getService(){return service;}
 public DebugTimelineEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}