package com.alpharip.staffmod.detectioncenter.cpuprofiler;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: stores a typed local record and publishes the same accepted input to the shared Detection Center bus. */
public final class DetectionCPUProfilerModule extends DetectionCenterModule {
 private final DetectionCPUProfilerValidator validator=new DetectionCPUProfilerValidator();
 private final CPUProfilerService service=new CPUProfilerService();
 public DetectionCPUProfilerModule(DetectionCenterBus bus){super("DetectionCPUProfiler","performance",bus);}
 public CPUProfilerService getService(){return service;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);
  if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);
  return super.publish(type,payload,timestampMillis);
 }
}