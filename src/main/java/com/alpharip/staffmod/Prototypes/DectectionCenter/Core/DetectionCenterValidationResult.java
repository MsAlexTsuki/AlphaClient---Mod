package com.alpharip.staffmod.detectioncenter.core;
public final class DetectionCenterValidationResult {
 private final boolean valid; private final String message;
 private DetectionCenterValidationResult(boolean valid,String message){this.valid=valid;this.message=message;}
 public static DetectionCenterValidationResult accepted(){return new DetectionCenterValidationResult(true,"Accepted");}
 public static DetectionCenterValidationResult rejected(String message){return new DetectionCenterValidationResult(false,message==null?"Rejected":message);}
 public boolean isValid(){return valid;} public String getMessage(){return message;}
}