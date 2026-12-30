package com.alpharip.staffmod.detectioncenter.debugoverlay;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Feature-bound validator for DetectionDebugOverlay. */
public final class DetectionDebugOverlayValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return delegate.validate("DetectionDebugOverlay",type,timestampMillis,payload);}
}