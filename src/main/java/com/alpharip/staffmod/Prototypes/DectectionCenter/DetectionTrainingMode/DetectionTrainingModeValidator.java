package com.alpharip.staffmod.detectioncenter.trainingmode;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Feature-bound validator for DetectionTrainingMode. */
public final class DetectionTrainingModeValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return delegate.validate("DetectionTrainingMode",type,timestampMillis,payload);}
}