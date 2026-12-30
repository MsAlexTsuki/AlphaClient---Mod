package com.alpharip.staffmod.staffops.ideas;
import com.alpharip.staffmod.prototypes.anticheatclientside.icemovementanalyzer.IceMovementAnalysisResult;
import com.alpharip.staffmod.prototypes.anticheatclientside.icemovementanalyzer.IceMovementAnalysisService;
import com.alpharip.staffmod.prototypes.anticheatclientside.icemovementanalyzer.IceMovementSnapshot;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Foundational finite-number observation store; it does not collect game events. */
public class IceMovementAnalyzer {
 private final List<Double> values=new ArrayList<Double>();
 public synchronized void record(double value){if(!Double.isNaN(value)&&!Double.isInfinite(value))values.add(value);}
 public synchronized int size(){return values.size();}
 public synchronized List<Double> snapshot(){return Collections.unmodifiableList(new ArrayList<Double>(values));}
 public synchronized double mean(){if(values.isEmpty())return 0.0D;double sum=0.0D;for(Double value:values)sum+=value;return sum/values.size();}
 public synchronized void reset(){values.clear();}
 public synchronized IceMovementSnapshot createSnapshot(){return new IceMovementSnapshot(snapshot());}
 public synchronized IceMovementAnalysisResult analyze(){return new IceMovementAnalysisService().analyze(createSnapshot(),IceMovementAnalysisSettings.defaults());}
}