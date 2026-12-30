package com.alpharip.staffmod.detectioncenter.screenshotcapture;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterBus;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterModule;
import com.alpharip.staffmod.detectioncenter.core.DetectionCenterValidationResult;
/** Feature adapter: stores a typed local record and publishes the same accepted input to the shared Detection Center bus. */
public final class DetectionScreenshotCaptureModule extends DetectionCenterModule {
 private final DetectionScreenshotCaptureValidator validator=new DetectionScreenshotCaptureValidator();
 private final ScreenshotCaptureService service=new ScreenshotCaptureService();
 public DetectionScreenshotCaptureModule(DetectionCenterBus bus){super("DetectionScreenshotCapture","evidence",bus);}
 public ScreenshotCaptureService getService(){return service;}
 public DetectionCenterValidationResult validate(String type,String payload,long timestampMillis){return validator.validate(type,payload,timestampMillis);}
 public DetectionCenterValidationResult publish(String type,String payload,long timestampMillis){
  DetectionCenterValidationResult result=validate(type,payload,timestampMillis);
  if(!result.isValid())return result;
  service.record(type,payload,timestampMillis);
  return super.publish(type,payload,timestampMillis);
 }
}