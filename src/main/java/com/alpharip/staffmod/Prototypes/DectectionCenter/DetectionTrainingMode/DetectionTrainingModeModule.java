package com.alpharip.staffmod.detectioncenter.trainingmode;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionTrainingMode to the shared Detection Center event bus. */
public final class DetectionTrainingModeModule extends DetectionCenterModule {
 private final DetectionTrainingModeValidator validator=new DetectionTrainingModeValidator();
 public DetectionTrainingModeModule(DetectionCenterBus bus){super("DetectionTrainingMode","training",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}