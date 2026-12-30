package com.alpharip.staffmod.detectioncenter.replaylinker;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionReplayLinker to the shared Detection Center event bus. */
public final class DetectionReplayLinkerModule extends DetectionCenterModule {
 private final DetectionReplayLinkerValidator validator=new DetectionReplayLinkerValidator();
 public DetectionReplayLinkerModule(DetectionCenterBus bus){super("DetectionReplayLinker","replay",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}