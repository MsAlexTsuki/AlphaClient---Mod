package com.alpharip.staffmod.detectioncenter.performanceprofiler;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionPerformanceProfilerModule extends DetectionCenterModule {
 private final DetectionPerformanceProfilerValidator validator=new DetectionPerformanceProfilerValidator();
 private final PerformanceProfilerService service=new PerformanceProfilerService();
 private final PerformanceProfilerEngine engine=new PerformanceProfilerEngine();
 public DetectionPerformanceProfilerModule(DetectionCenterBus bus){super("DetectionPerformanceProfiler","performance",bus);}
 public PerformanceProfilerService getService(){return service;}
 public PerformanceProfilerEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}