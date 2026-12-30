package com.alpharip.staffmod.detectioncenter.permissionguard;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Feature-bound validator for DetectionPermissionGuard. */
public final class DetectionPermissionGuardValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return delegate.validate("DetectionPermissionGuard",type,timestampMillis,payload);}
}