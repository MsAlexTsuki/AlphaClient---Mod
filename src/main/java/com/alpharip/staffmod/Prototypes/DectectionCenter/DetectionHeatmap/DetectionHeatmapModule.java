package com.alpharip.staffmod.detectioncenter.heatmap;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionHeatmap to the shared Detection Center event bus. */
public final class DetectionHeatmapModule extends DetectionCenterModule {
 private final DetectionHeatmapValidator validator=new DetectionHeatmapValidator();
 public DetectionHeatmapModule(DetectionCenterBus bus){super("DetectionHeatmap","visualization",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}