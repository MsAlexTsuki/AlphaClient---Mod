package com.alpharip.staffmod.detectioncenter.debugoverlay;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionDebugOverlayModule extends DetectionCenterModule {
 private final DetectionDebugOverlayValidator validator=new DetectionDebugOverlayValidator();
 private final DebugOverlayService service=new DebugOverlayService();
 private final DebugOverlayEngine engine=new DebugOverlayEngine();
 public DetectionDebugOverlayModule(DetectionCenterBus bus){super("DetectionDebugOverlay","debugging",bus);}
 public DebugOverlayService getService(){return service;}
 public DebugOverlayEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}