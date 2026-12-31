package com.alpharip.staffmod.prototypes.anticheatclientside.detectioncalibration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Calculates calibration statistics and applies caller-configured sample/stability requirements. */
public final class DetectionCalibrationEngine {
 public DetectionCalibrationResult analyze(List<Double> samples,DetectionCalibrationSettings settings){
  DetectionCalibrationValidation validation=new DetectionCalibrationValidator().validate(samples,settings);
  if(!validation.isValid())return new DetectionCalibrationResult(validation,null,DetectionCalibrationStatus.INVALID_INPUT,settings==null?0L:settings.getMinimumSamples());
  if(samples.isEmpty())return new DetectionCalibrationResult(validation,null,DetectionCalibrationStatus.INSUFFICIENT_SAMPLES,settings.getMinimumSamples());
  List<Double> sorted=new ArrayList<Double>(samples);Collections.sort(sorted);
  double mean=0.0D,m2=0.0D,min=sorted.get(0),max=sorted.get(sorted.size()-1);long count=0L;
  for(Double value:samples){count++;double delta=value-mean;mean+=delta/count;m2+=delta*(value-mean);}
  double variance=count>1?m2/(count-1):0.0D;
  double median=sorted.size()%2==1?sorted.get(sorted.size()/2):(sorted.get(sorted.size()/2-1)/2.0D+sorted.get(sorted.size()/2)/2.0D);
  DetectionCalibrationStatistics stats=new DetectionCalibrationStatistics(count,min,max,mean,median,variance,Math.sqrt(Math.max(0.0D,variance)));
  if(count<settings.getMinimumSamples())return new DetectionCalibrationResult(validation,stats,DetectionCalibrationStatus.INSUFFICIENT_SAMPLES,settings.getMinimumSamples());
  if(!settings.hasStabilityLimit())return new DetectionCalibrationResult(validation,stats,DetectionCalibrationStatus.CALIBRATED,settings.getMinimumSamples());
  DetectionCalibrationStatus status=stats.getSampleStandardDeviation()<=settings.getMaximumStandardDeviation()?DetectionCalibrationStatus.STABLE:DetectionCalibrationStatus.UNSTABLE;
  return new DetectionCalibrationResult(validation,stats,status,settings.getMinimumSamples());
 }
}
