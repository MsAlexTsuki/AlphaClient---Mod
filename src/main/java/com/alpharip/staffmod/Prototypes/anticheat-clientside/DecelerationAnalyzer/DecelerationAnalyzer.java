package com.alpharip.staffmod.staffops.ideas;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import com.alpharip.staffmod.prototypes.anticheatclientside.decelerationanalyzer.*;
/** Caller-fed observation collector with optional sequence analysis. */
public class DecelerationAnalyzer {
 private final List<Double> observations=new ArrayList<Double>();
 public synchronized void addObservation(double value){if(!Double.isNaN(value)&&!Double.isInfinite(value))observations.add(value);}
 public synchronized List<Double> getObservations(){return Collections.unmodifiableList(new ArrayList<Double>(observations));}
 public synchronized int getObservationCount(){return observations.size();}
 public synchronized double getAverage(){if(observations.isEmpty())return 0.0D;double total=0.0D;for(Double value:observations)total+=value;return total/observations.size();}
 public synchronized void clear(){observations.clear();}
 public DecelerationAnalysis analyze(DecelerationSettings settings){return new DecelerationService().analyze(getObservations(),settings);}
}
