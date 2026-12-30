package com.alpharip.staffmod.detectioncenter.heatmap;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: stores a typed local record and publishes the same accepted input to the shared Detection Center bus. */
public final class DetectionHeatmapModule extends DetectionCenterModule {
 private final DetectionHeatmapValidator validator=new DetectionHeatmapValidator();
 private final HeatmapService service=new HeatmapService();
 public DetectionHeatmapModule(DetectionCenterBus bus){super("DetectionHeatmap","visualization",bus);}
 public HeatmapService getService(){return service;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);
  if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);
  return super.publish(type,payload,timestampMillis);
 }
}