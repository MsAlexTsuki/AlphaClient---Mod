package com.alpharip.staffmod.Prototypes.AccelerationAnalyzer;
import java.util.*;
/** Compatibility facade preserving the original observation API. */
public final class AccelerationAnalyzer {
 private final List<Double> observations=new ArrayList<Double>();private final AccelerationAnalyzerService service;
 public AccelerationAnalyzer(){AccelerationSettings s=new AccelerationSettings();service=new AccelerationAnalyzerService(new InMemoryAccelerationRepository(),s,new AccelerationValidator(),new AccelerationClock());}
 public synchronized void addObservation(double value){if(!Double.isNaN(value)&&!Double.isInfinite(value)){observations.add(value);service.record(value,"legacy",System.currentTimeMillis());}}
 public synchronized List<Double> getObservations(){return Collections.unmodifiableList(new ArrayList<Double>(observations));}
 public synchronized int getObservationCount(){return observations.size();}
 public synchronized double getAverage(){if(observations.isEmpty())return 0.0D;double total=0.0D;for(Double v:observations)total+=v;return total/observations.size();}
 public synchronized void clear(){observations.clear();service.clear();}
 public AccelerationAnalyzerService getService(){return service;}
}
