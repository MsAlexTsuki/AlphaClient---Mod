package com.alpharip.staffmod.detectioncenter.performancemonitor;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionPerformanceMonitor to the shared Detection Center event bus. */
public final class DetectionPerformanceMonitorModule extends DetectionCenterModule {
 private final DetectionPerformanceMonitorValidator validator=new DetectionPerformanceMonitorValidator();
 public DetectionPerformanceMonitorModule(DetectionCenterBus bus){super("DetectionPerformanceMonitor","performance",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}