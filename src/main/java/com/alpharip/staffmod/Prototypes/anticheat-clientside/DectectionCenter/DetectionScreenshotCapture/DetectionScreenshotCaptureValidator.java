package com.alpharip.staffmod.detectioncenter.screenshotcapture;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidator;
/** Validates records accepted by the DetectionScreenshotCapture service before they enter the shared event stream. */
public final class DetectionScreenshotCaptureValidator {
 private final DetectionCenterValidator delegate=new DetectionCenterValidator();
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){
  if(type==null||type.trim().isEmpty())return DetectionCenterValidationResult.rejected("DetectionScreenshotCapture: record type is required.");
  if(payload==null)return DetectionCenterValidationResult.rejected("DetectionScreenshotCapture: payload is required.");
  if(timestampMillis<0L)return DetectionCenterValidationResult.rejected("DetectionScreenshotCapture: timestamp must be non-negative.");
  return delegate.validate("DetectionScreenshotCapture",type,timestampMillis,payload);
 }
}