package com.alpharip.staffmod.detectioncenter.simulationmode;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionSimulationMode to the shared Detection Center event bus. */
public final class DetectionSimulationModeModule extends DetectionCenterModule {
 private final DetectionSimulationModeValidator validator=new DetectionSimulationModeValidator();
 public DetectionSimulationModeModule(DetectionCenterBus bus){super("DetectionSimulationMode","simulation",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}