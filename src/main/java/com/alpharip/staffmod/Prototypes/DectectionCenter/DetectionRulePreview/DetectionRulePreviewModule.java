package com.alpharip.staffmod.detectioncenter.rulepreview;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionRulePreview to the shared Detection Center event bus. */
public final class DetectionRulePreviewModule extends DetectionCenterModule {
 private final DetectionRulePreviewValidator validator=new DetectionRulePreviewValidator();
 public DetectionRulePreviewModule(DetectionCenterBus bus){super("DetectionRulePreview","rules",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}