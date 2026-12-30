package com.alpharip.staffmod.detectioncenter.scenariosimulator;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionScenarioSimulator to the shared Detection Center event bus. */
public final class DetectionScenarioSimulatorModule extends DetectionCenterModule {
 private final DetectionScenarioSimulatorValidator validator=new DetectionScenarioSimulatorValidator();
 public DetectionScenarioSimulatorModule(DetectionCenterBus bus){super("DetectionScenarioSimulator","simulation",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}