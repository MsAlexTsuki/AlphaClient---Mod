package com.alpharip.staffmod.detectioncenter.screenshotcapture;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Connects DetectionScreenshotCapture to the shared Detection Center event bus. */
public final class DetectionScreenshotCaptureModule extends DetectionCenterModule {
 private final DetectionScreenshotCaptureValidator validator=new DetectionScreenshotCaptureValidator();
 public DetectionScreenshotCaptureModule(DetectionCenterBus bus){super("DetectionScreenshotCapture","evidence",bus);}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){DetectionCenterValidationResult v=validate(type,payload,timestampMillis);return v.isValid()?super.publish(type,payload,timestampMillis):v;}
}