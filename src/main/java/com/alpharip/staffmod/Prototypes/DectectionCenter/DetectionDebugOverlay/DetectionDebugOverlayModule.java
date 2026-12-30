package com.alpharip.staffmod.detectioncenter.debugoverlay;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionDebugOverlay to the shared Detection Center event bus. */
public final class DetectionDebugOverlayModule extends DetectionCenterModule {
 private final DetectionDebugOverlayValidator validator=new DetectionDebugOverlayValidator();
 public DetectionDebugOverlayModule(DetectionCenterBus bus){super("DetectionDebugOverlay","debugging",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}