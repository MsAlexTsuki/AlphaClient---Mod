package com.alpharip.staffmod.detectioncenter.ruleeditor;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionRuleEditor to the shared Detection Center event bus. */
public final class DetectionRuleEditorModule extends DetectionCenterModule {
 private final DetectionRuleEditorValidator validator=new DetectionRuleEditorValidator();
 public DetectionRuleEditorModule(DetectionCenterBus bus){super("DetectionRuleEditor","rules",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}