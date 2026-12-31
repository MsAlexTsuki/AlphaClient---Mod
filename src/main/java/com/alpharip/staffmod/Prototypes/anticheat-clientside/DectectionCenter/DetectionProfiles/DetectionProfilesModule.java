package com.alpharip.staffmod.detectioncenter.profiles;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionProfilesModule extends DetectionCenterModule {
 private final DetectionProfilesValidator validator=new DetectionProfilesValidator();
 private final ProfilesService service=new ProfilesService();
 private final ProfilesEngine engine=new ProfilesEngine();
 public DetectionProfilesModule(DetectionCenterBus bus){super("DetectionProfiles","configuration",bus);}
 public ProfilesService getService(){return service;}
 public ProfilesEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}