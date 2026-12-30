package com.alpharip.staffmod.detectioncenter.scenariosimulator;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Feature-bound validator for DetectionScenarioSimulator. */
public final class DetectionScenarioSimulatorValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return delegate.validate("DetectionScenarioSimulator",type,timestampMillis,payload);}
}