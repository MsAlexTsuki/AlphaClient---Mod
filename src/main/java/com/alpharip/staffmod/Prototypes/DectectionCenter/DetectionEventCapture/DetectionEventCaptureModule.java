package com.alpharip.staffmod.detectioncenter.eventcapture;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionEventCapture to the shared Detection Center event bus. */
public final class DetectionEventCaptureModule extends DetectionCenterModule {
 private final DetectionEventCaptureValidator validator=new DetectionEventCaptureValidator();
 public DetectionEventCaptureModule(DetectionCenterBus bus){super("DetectionEventCapture","events",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}