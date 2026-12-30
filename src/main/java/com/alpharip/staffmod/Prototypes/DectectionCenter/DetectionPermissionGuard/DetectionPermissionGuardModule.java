package com.alpharip.staffmod.detectioncenter.permissionguard;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionPermissionGuardModule extends DetectionCenterModule {
 private final DetectionPermissionGuardValidator validator=new DetectionPermissionGuardValidator();
 private final PermissionGuardService service=new PermissionGuardService();
 private final PermissionGuardEngine engine=new PermissionGuardEngine();
 public DetectionPermissionGuardModule(DetectionCenterBus bus){super("DetectionPermissionGuard","policy",bus);}
 public PermissionGuardService getService(){return service;}
 public PermissionGuardEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}