package com.alpharip.staffmod.Prototypes.anticheat_clientside.StrafePatternAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Preserves the original finite-double collector API and adds optional descriptive sequence analysis. */
public class StrafePatternAnalyzer {
 private final List<Double> observations=new ArrayList<Double>();
 public void addObservation(double value){if(!Double.isNaN(value)&&!Double.isInfinite(value))observations.add(value);}
 public List<Double> getObservations(){return Collections.unmodifiableList(new ArrayList<Double>(observations));}
 public int getObservationCount(){return observations.size();}
 public double getAverage(){if(observations.isEmpty())return 0.0D;double total=0.0D;for(Double value:observations)total+=value;return total/observations.size();}
 public void clear(){observations.clear();}
 public StrafePatternResult analyze(StrafePatternSettings settings){return new StrafePatternService().analyze(new StrafePatternSnapshot(getObservations()),settings);}
}