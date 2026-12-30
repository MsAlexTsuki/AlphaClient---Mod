package com.alpharip.staffmod.prototypes.anticheatclientside.detectionsensitivity;
/** Immutable result of validating a raw sensitivity input. */
public final class DetectionSensitivityValidation {
 private final boolean valid; private final double normalizedValue; private final String message;
 public DetectionSensitivityValidation(boolean valid,double normalizedValue,String message){this.valid=valid;this.normalizedValue=normalizedValue;this.message=message==null?"":message;}
 public boolean isValid(){return valid;} public double getNormalizedValue(){return normalizedValue;} public String getMessage(){return message;}
}
