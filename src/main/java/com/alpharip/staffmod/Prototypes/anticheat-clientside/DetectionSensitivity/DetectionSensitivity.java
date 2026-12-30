package com.alpharip.staffmod.prototypes.anticheatclientside.detectionsensitivity;
/** Represents a normalized sensitivity value between 0 and 1. */
public class DetectionSensitivity {
 private double value=0.5D;
 public DetectionSensitivity(){}
 public DetectionSensitivity(double value){setValue(value);}
 public synchronized double getValue(){return value;}
 public synchronized void setValue(double value){
  if(Double.isNaN(value)||Double.isInfinite(value))throw new IllegalArgumentException("value must be finite");
  this.value=Math.max(0.0D,Math.min(1.0D,value));
 }
 public synchronized DetectionSensitivitySnapshot snapshot(){return new DetectionSensitivitySnapshot(value);}
}
