package com.alpharip.staffmod.detectioncenter.ignorelist;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionIgnoreList to the shared Detection Center event bus. */
public final class DetectionIgnoreListModule extends DetectionCenterModule {
 private final DetectionIgnoreListValidator validator=new DetectionIgnoreListValidator();
 public DetectionIgnoreListModule(DetectionCenterBus bus){super("DetectionIgnoreList","policy",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}