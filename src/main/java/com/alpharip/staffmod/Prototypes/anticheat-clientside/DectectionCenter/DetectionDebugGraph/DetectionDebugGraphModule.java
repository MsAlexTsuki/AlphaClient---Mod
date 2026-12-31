package com.alpharip.staffmod.detectioncenter.debuggraph;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionDebugGraphModule extends DetectionCenterModule {
 private final DetectionDebugGraphValidator validator=new DetectionDebugGraphValidator();
 private final DebugGraphService service=new DebugGraphService();
 private final DebugGraphEngine engine=new DebugGraphEngine();
 public DetectionDebugGraphModule(DetectionCenterBus bus){super("DetectionDebugGraph","debugging",bus);}
 public DebugGraphService getService(){return service;}
 public DebugGraphEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}