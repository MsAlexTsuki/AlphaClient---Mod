package com.alpharip.staffmod.detectioncenter.investigationassistant;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionInvestigationAssistant to the shared Detection Center event bus. */
public final class DetectionInvestigationAssistantModule extends DetectionCenterModule {
 private final DetectionInvestigationAssistantValidator validator=new DetectionInvestigationAssistantValidator();
 public DetectionInvestigationAssistantModule(DetectionCenterBus bus){super("DetectionInvestigationAssistant","investigation",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}