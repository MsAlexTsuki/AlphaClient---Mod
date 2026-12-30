package com.alpharip.staffmod.staffops.ideas;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import com.alpharip.staffmod.prototypes.anticheatclientside.damagemovementanalyzer.*;
/** Foundational observation store; it does not collect game events automatically. */
public class DamageMovementAnalyzer {
 private final List<Double> values=new ArrayList<Double>();
 public synchronized void record(double value){if(!Double.isNaN(value)&&!Double.isInfinite(value))values.add(value);}
 public synchronized int size(){return values.size();}
 public synchronized List<Double> snapshot(){return Collections.unmodifiableList(new ArrayList<Double>(values));}
 public synchronized double mean(){if(values.isEmpty())return 0.0D;double sum=0.0D;for(Double v:values)sum+=v;return sum/values.size();}
 public synchronized void reset(){values.clear();}
 public DamageMovementAnalysis analyze(DamageMovementSettings settings){return new DamageMovementService().analyze(snapshot(),settings);}
}
