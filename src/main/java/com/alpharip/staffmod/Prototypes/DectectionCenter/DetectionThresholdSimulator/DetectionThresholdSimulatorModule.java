package com.alpharip.staffmod.detectioncenter.thresholdsimulator;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionThresholdSimulator to the shared Detection Center event bus. */
public final class DetectionThresholdSimulatorModule extends DetectionCenterModule {
 private final DetectionThresholdSimulatorValidator validator=new DetectionThresholdSimulatorValidator();
 public DetectionThresholdSimulatorModule(DetectionCenterBus bus){super("DetectionThresholdSimulator","simulation",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}