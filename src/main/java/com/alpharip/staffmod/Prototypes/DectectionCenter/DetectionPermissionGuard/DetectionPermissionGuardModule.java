package com.alpharip.staffmod.detectioncenter.permissionguard;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionPermissionGuard to the shared Detection Center event bus. */
public final class DetectionPermissionGuardModule extends DetectionCenterModule {
 private final DetectionPermissionGuardValidator validator=new DetectionPermissionGuardValidator();
 public DetectionPermissionGuardModule(DetectionCenterBus bus){super("DetectionPermissionGuard","policy",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}