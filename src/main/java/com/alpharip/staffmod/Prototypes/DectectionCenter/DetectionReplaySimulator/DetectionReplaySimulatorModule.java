package com.alpharip.staffmod.detectioncenter.replaysimulator;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionReplaySimulator to the shared Detection Center event bus. */
public final class DetectionReplaySimulatorModule extends DetectionCenterModule {
 private final DetectionReplaySimulatorValidator validator=new DetectionReplaySimulatorValidator();
 public DetectionReplaySimulatorModule(DetectionCenterBus bus){super("DetectionReplaySimulator","replay",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}