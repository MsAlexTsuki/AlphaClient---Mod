package com.alpharip.staffmod.staffops.ideas;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import com.alpharip.staffmod.prototypes.anticheatclientside.detectioncalibration.*;
/** Thread-safe calibration sample collector preserving the original public API. */
public class DetectionCalibration {
 private final List<Double> samples=new ArrayList<Double>();
 private double runningMean;
 private double runningM2;
 public synchronized void addSample(double sample){
  if(Double.isNaN(sample)||Double.isInfinite(sample))throw new IllegalArgumentException("sample must be finite");
  samples.add(sample);
  long count=samples.size();
  double delta=sample-runningMean;
  runningMean+=delta/count;
  runningM2+=delta*(sample-runningMean);
 }
 public synchronized long getSampleCount(){return samples.size();}
 public synchronized double getMean(){return samples.isEmpty()?0.0D:runningMean;}
 public synchronized boolean isCalibrated(long minimumSamples){return samples.size()>=Math.max(1L,minimumSamples);}
 public synchronized void reset(){samples.clear();runningMean=0.0D;runningM2=0.0D;}
 public synchronized List<Double> snapshot(){return Collections.unmodifiableList(new ArrayList<Double>(samples));}
 public DetectionCalibrationResult analyze(DetectionCalibrationSettings settings){return new DetectionCalibrationService().analyze(snapshot(),settings);}
}
