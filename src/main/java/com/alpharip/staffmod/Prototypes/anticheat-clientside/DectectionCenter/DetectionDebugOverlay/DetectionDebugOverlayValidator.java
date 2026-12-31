package com.alpharip.staffmod.detectioncenter.debugoverlay;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionDebugOverlay service before they enter the shared event stream. */
public final class DetectionDebugOverlayValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionDebugOverlay: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionDebugOverlay: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionDebugOverlay: timestamp must be non-negative.");
  return delegate.validate("DetectionDebugOverlay",type,timestampMillis,payload);
 }
}