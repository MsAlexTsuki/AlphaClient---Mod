package com.alpharip.staffmod.prototypes.anticheatclientside.detectionsensitivity;
/** Immutable finite ordered numeric range used for explicit threshold mapping. */
public final class DetectionSensitivityRange {
 private final double minimum,maximum;
 public DetectionSensitivityRange(double minimum,double maximum){
  if(!finite(minimum)||!finite(maximum)||maximum<minimum)throw new IllegalArgumentException("range must be finite and maximum must be >= minimum");
  this.minimum=minimum;this.maximum=maximum;
 }
 private static boolean finite(double v){return !Double.isNaN(v)&&!Double.isInfinite(v);}
 public double getMinimum(){return minimum;} public double getMaximum(){return maximum;}
 public double getSpan(){return maximum-minimum;}
}
