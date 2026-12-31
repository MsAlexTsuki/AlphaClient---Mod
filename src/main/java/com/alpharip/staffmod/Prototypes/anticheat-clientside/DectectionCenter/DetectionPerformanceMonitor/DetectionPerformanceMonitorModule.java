package com.alpharip.staffmod.detectioncenter.performancemonitor;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionPerformanceMonitorModule extends DetectionCenterModule {
 private final DetectionPerformanceMonitorValidator validator=new DetectionPerformanceMonitorValidator();
 private final PerformanceMonitorService service=new PerformanceMonitorService();
 private final PerformanceMonitorEngine engine=new PerformanceMonitorEngine();
 public DetectionPerformanceMonitorModule(DetectionCenterBus bus){super("DetectionPerformanceMonitor","performance",bus);}
 public PerformanceMonitorService getService(){return service;}
 public PerformanceMonitorEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}