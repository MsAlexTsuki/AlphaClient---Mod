package com.alpharip.staffmod.prototypes.anticheatclientside.detectionsensitivity;
/** Validates finite input and reports the value after the source class's clamp rule. */
public final class DetectionSensitivityValidator {
 public DetectionSensitivityValidation validate(double value){
  if(Double.isNaN(value)||Double.isInfinite(value))return new DetectionSensitivityValidation(false,Double.NaN,"Sensitivity must be finite.");
  double normalized=Math.max(0.0D,Math.min(1.0D,value));
  String message=normalized==value?"Value is already within the normalized range.":"Value is outside [0,1] and will be clamped.";
  return new DetectionSensitivityValidation(true,normalized,message);
 }
}
