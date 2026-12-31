package com.alpharip.staffmod.detectioncenter.graph;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionGraphModule extends DetectionCenterModule {
 private final DetectionGraphValidator validator=new DetectionGraphValidator();
 private final GraphService service=new GraphService();
 private final GraphEngine engine=new GraphEngine();
 public DetectionGraphModule(DetectionCenterBus bus){super("DetectionGraph","visualization",bus);}
 public GraphService getService(){return service;}
 public GraphEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}