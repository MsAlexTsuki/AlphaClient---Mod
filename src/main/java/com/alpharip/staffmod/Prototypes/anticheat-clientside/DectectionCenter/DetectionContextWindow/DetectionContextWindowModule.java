package com.alpharip.staffmod.detectioncenter.contextwindow;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionContextWindowModule extends DetectionCenterModule {
 private final DetectionContextWindowValidator validator=new DetectionContextWindowValidator();
 private final ContextWindowService service=new ContextWindowService();
 private final ContextWindowEngine engine=new ContextWindowEngine();
 public DetectionContextWindowModule(DetectionCenterBus bus){super("DetectionContextWindow","context",bus);}
 public ContextWindowService getService(){return service;}
 public ContextWindowEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}