package com.alpharip.staffmod.detectioncenter.permissionguard;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionPermissionGuard service before they enter the shared event stream. */
public final class DetectionPermissionGuardValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionPermissionGuard: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionPermissionGuard: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionPermissionGuard: timestamp must be non-negative.");
  return delegate.validate("DetectionPermissionGuard",type,timestampMillis,payload);
 }
}