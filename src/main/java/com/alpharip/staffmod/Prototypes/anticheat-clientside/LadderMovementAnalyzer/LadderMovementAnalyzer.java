package com.alpharip.staffmod.staffops.ideas;
import java.util.*;
/** Caller-driven scalar observation store; it does not collect Minecraft events. */
public class LadderMovementAnalyzer {
 private final List<Double> values=new ArrayList<Double>();
 public void record(double value){if(!Double.isNaN(value)&&!Double.isInfinite(value))values.add(value);}
 public int size(){return values.size();}
 public List<Double> snapshot(){return Collections.unmodifiableList(new ArrayList<Double>(values));}
 public double mean(){if(values.isEmpty())return 0.0D;double sum=0.0D;for(Double v:values)sum+=v;return sum/values.size();}
 public void reset(){values.clear();}
 public LadderMovementSnapshot createSnapshot(){return new LadderMovementSnapshot(values);}
 public LadderMovementAnalysisResult analyze(){return new LadderMovementAnalysisService().analyze(createSnapshot());}
}