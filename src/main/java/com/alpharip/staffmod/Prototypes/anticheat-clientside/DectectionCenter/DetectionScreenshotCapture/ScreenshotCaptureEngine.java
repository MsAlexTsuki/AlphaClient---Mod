package com.alpharip.staffmod.detectioncenter.screenshotcapture;
/** Feature-specific domain algorithms for DetectionScreenshotCapture: external screenshot-reference validation. */
public final class ScreenshotCaptureEngine {
 public boolean isValidReference(String reference){
 if(reference==null||reference.trim().isEmpty()||reference.length()>2048)return false;String s=reference.trim().toLowerCase(java.util.Locale.ROOT);
 return s.startsWith("https://")||s.startsWith("http://")||s.startsWith("capture-ref:");
}
}