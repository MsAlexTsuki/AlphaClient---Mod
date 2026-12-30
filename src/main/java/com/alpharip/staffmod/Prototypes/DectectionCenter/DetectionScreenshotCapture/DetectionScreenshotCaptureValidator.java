package com.alpharip.staffmod.detectioncenter.screenshotcapture;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Feature-bound validator for DetectionScreenshotCapture. */
public final class DetectionScreenshotCaptureValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return delegate.validate("DetectionScreenshotCapture",type,timestampMillis,payload);}
}