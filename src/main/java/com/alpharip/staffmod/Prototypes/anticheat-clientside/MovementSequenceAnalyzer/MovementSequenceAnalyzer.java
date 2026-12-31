package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementSequenceAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Original finite-scalar observation collector with additive sequence analysis entry points. */
public class MovementSequenceAnalyzer {
 private final List<Double> values=new ArrayList<Double>();
 public void record(double value){if(!Double.isNaN(value)&&!Double.isInfinite(value))values.add(value);}
 public int size(){return values.size();}
 public List<Double> snapshot(){return Collections.unmodifiableList(new ArrayList<Double>(values));}
 public double mean(){if(values.isEmpty())return 0.0D;double sum=0.0D;for(Double value:values)sum+=value;return sum/values.size();}
 public void reset(){values.clear();}
 public MovementSequenceSnapshot createSnapshot(){return new MovementSequenceSnapshot(snapshot());}
 public MovementSequenceAnalysisResult analyze(){return new MovementSequenceAnalysisService().analyze(createSnapshot(),new MovementSequenceSettings());}
}