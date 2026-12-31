package com.alpharip.staffmod.detectioncenter.memoryprofiler;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionMemoryProfilerModule extends DetectionCenterModule {
 private final DetectionMemoryProfilerValidator validator=new DetectionMemoryProfilerValidator();
 private final MemoryProfilerService service=new MemoryProfilerService();
 private final MemoryProfilerEngine engine=new MemoryProfilerEngine();
 public DetectionMemoryProfilerModule(DetectionCenterBus bus){super("DetectionMemoryProfiler","performance",bus);}
 public MemoryProfilerService getService(){return service;}
 public MemoryProfilerEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}