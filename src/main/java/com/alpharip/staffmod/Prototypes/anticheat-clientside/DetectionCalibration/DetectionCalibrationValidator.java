package com.alpharip.staffmod.prototypes.anticheatclientside.detectioncalibration;
import java.util.ArrayList;
import java.util.List;
/** Validates calibration settings and caller-provided samples. */
public final class DetectionCalibrationValidator {
 public DetectionCalibrationValidation validate(List<Double> samples,DetectionCalibrationSettings settings){
  List<String> issues=new ArrayList<String>();
  if(samples==null)issues.add("Calibration sample list is missing.");
  if(settings==null)issues.add("Calibration settings are missing.");
  if(settings!=null){
   if(settings.getMinimumSamples()<1L)issues.add("Minimum sample count must be at least one.");
   if(settings.getMaximumSamples()<1)issues.add("Maximum sample count must be positive.");
   if(settings.getMinimumSamples()>settings.getMaximumSamples())issues.add("Minimum sample count cannot exceed maximum sample count.");
   double limit=settings.getMaximumStandardDeviation();
   if(Double.isNaN(limit)||Double.isInfinite(limit)||limit< -1.0D)issues.add("Maximum standard deviation must be -1 (disabled) or a finite non-negative value.");
  }
  if(samples!=null){
   if(settings!=null&&settings.getMaximumSamples()>0&&samples.size()>settings.getMaximumSamples())issues.add("Sample count exceeds configured maximum.");
   for(int i=0;i<samples.size();i++){Double value=samples.get(i);if(value==null||Double.isNaN(value)||Double.isInfinite(value))issues.add("Sample at index "+i+" is null or non-finite.");}
  }
  return new DetectionCalibrationValidation(issues);
 }
}
