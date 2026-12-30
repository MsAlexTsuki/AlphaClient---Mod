package com.alpharip.staffmod.detectioncenter.thresholdsimulator;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Feature-bound validator for DetectionThresholdSimulator. */
public final class DetectionThresholdSimulatorValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return delegate.validate("DetectionThresholdSimulator",type,timestampMillis,payload);}
}