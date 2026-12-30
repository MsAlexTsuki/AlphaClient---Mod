package com.alpharip.staffmod.detectioncenter.cpuprofiler;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionCPUProfilerModule extends DetectionCenterModule {
 private final DetectionCPUProfilerValidator validator=new DetectionCPUProfilerValidator();
 private final CPUProfilerService service=new CPUProfilerService();
 private final CPUProfilerEngine engine=new CPUProfilerEngine();
 public DetectionCPUProfilerModule(DetectionCenterBus bus){super("DetectionCPUProfiler","performance",bus);}
 public CPUProfilerService getService(){return service;}
 public CPUProfilerEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}