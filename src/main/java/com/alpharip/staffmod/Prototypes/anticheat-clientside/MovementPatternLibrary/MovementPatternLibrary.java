package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPatternLibrary;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Stores caller-supplied finite scalar observations; no movement meaning is assumed. */
public class MovementPatternLibrary {
 private final List<Double> observations=new ArrayList<Double>();
 public void addObservation(double value){if(!Double.isNaN(value)&&!Double.isInfinite(value))observations.add(value);}
 public List<Double> getObservations(){return Collections.unmodifiableList(new ArrayList<Double>(observations));}
 public int getObservationCount(){return observations.size();}
 public double getAverage(){if(observations.isEmpty())return 0.0D;double total=0.0D;for(Double v:observations)total+=v;return total/observations.size();}
 public void clear(){observations.clear();}
 public MovementPatternSnapshot createSnapshot(){return new MovementPatternSnapshot(getObservations());}
 public MovementPatternAnalysisResult analyze(){return new MovementPatternAnalysisService().analyze(createSnapshot(),new MovementPatternSettings());}
}