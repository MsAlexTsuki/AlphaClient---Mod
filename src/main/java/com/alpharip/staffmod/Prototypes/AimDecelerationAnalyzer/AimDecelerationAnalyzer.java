package com.alpharip.staffmod.Prototypes.AimDecelerationAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Compatibility facade preserving the original scalar record, size, snapshot, mean, and reset API.
 * Scalar values are treated as signed angular-velocity samples in the structured service. */
public final class AimDecelerationAnalyzer {
 private final List<Double> values=new ArrayList<Double>();
 private final AimDecelerationService service=new AimDecelerationService(new AimDecelerationSettings(),new SystemAimVelocityClock());
 public synchronized void record(double value){if(Double.isNaN(value)||Double.isInfinite(value))return;values.add(value);service.record("legacy",value);}
 public synchronized int size(){return values.size();}
 public synchronized List<Double> snapshot(){return Collections.unmodifiableList(new ArrayList<Double>(values));}
 public synchronized double mean(){if(values.isEmpty())return 0.0D;double sum=0;for(Double v:values)sum+=v;return sum/values.size();}
 public synchronized void reset(){values.clear();service.reset();}
 public AimDecelerationService getService(){return service;}
}