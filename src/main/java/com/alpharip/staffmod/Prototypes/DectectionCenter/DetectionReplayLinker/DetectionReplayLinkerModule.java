package com.alpharip.staffmod.detectioncenter.replaylinker;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: owns the feature service and domain engine, then publishes accepted records to the shared bus. */
public final class DetectionReplayLinkerModule extends DetectionCenterModule {
 private final DetectionReplayLinkerValidator validator=new DetectionReplayLinkerValidator();
 private final ReplayLinkerService service=new ReplayLinkerService();
 private final ReplayLinkerEngine engine=new ReplayLinkerEngine();
 public DetectionReplayLinkerModule(DetectionCenterBus bus){super("DetectionReplayLinker","replay",bus);}
 public ReplayLinkerService getService(){return service;}
 public ReplayLinkerEngine getEngine(){return engine;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);return super.publish(type,payload,timestampMillis);
 }
}