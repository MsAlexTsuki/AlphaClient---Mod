package com.alpharip.staffmod.prototypes.anticheatclientside.detectionsensitivity;
/** Maps normalized sensitivity linearly into a caller-defined numeric range. */
public final class DetectionSensitivityThresholdMapper {
 public double map(DetectionSensitivitySnapshot sensitivity,DetectionSensitivityRange range){
  if(sensitivity==null)throw new IllegalArgumentException("sensitivity is required");
  if(range==null)throw new IllegalArgumentException("range is required");
  return range.getMinimum()+sensitivity.getValue()*range.getSpan();
 }
 public double map(double sensitivity,DetectionSensitivityRange range){
  DetectionSensitivitySnapshot snapshot=new DetectionSensitivitySnapshot(sensitivity);
  return map(snapshot,range);
 }
}
