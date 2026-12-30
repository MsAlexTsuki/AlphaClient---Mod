package com.alpharip.staffmod.detectioncenter.eventlogger;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionEventLoggerModule extends DetectionCenterModule {
 private final DetectionEventLoggerValidator validator=new DetectionEventLoggerValidator();
 private final EventLoggerService service=new EventLoggerService();
 private final EventLoggerEngine engine=new EventLoggerEngine();
 public DetectionEventLoggerModule(DetectionCenterBus bus){super("DetectionEventLogger","events",bus);}
 public EventLoggerService getService(){return service;}
 public EventLoggerEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}