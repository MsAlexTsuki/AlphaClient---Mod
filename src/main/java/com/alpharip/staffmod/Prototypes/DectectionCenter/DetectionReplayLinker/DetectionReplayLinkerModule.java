package com.alpharip.staffmod.detectioncenter.replaylinker;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: stores a typed local record and publishes the same accepted input to the shared Detection Center bus. */
public final class DetectionReplayLinkerModule extends DetectionCenterModule {
 private final DetectionReplayLinkerValidator validator=new DetectionReplayLinkerValidator();
 private final ReplayLinkerService service=new ReplayLinkerService();
 public DetectionReplayLinkerModule(DetectionCenterBus bus){super("DetectionReplayLinker","replay",bus);}
 public ReplayLinkerService getService(){return service;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);
  if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);
  return super.publish(type,payload,timestampMillis);
 }
}