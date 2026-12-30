package com.alpharip.staffmod.detectioncenter.cooldown;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionCooldown service before they enter the shared event stream. */
public final class DetectionCooldownValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionCooldown: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionCooldown: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionCooldown: timestamp must be non-negative.");
  return delegate.validate("DetectionCooldown",type,timestampMillis,payload);
 }
}