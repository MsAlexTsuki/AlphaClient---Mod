package com.alpharip.staffmod.detectioncenter.eventaggregator;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionEventAggregator to the shared Detection Center event bus. */
public final class DetectionEventAggregatorModule extends DetectionCenterModule {
 private final DetectionEventAggregatorValidator validator=new DetectionEventAggregatorValidator();
 public DetectionEventAggregatorModule(DetectionCenterBus bus){super("DetectionEventAggregator","events",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}