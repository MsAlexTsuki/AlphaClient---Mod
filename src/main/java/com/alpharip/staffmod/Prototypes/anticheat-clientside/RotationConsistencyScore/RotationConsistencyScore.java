package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationConsistencyScore;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Original finite-double observation collector; values have no defined score scale. */
public class RotationConsistencyScore {
 private final List<Double> values=new ArrayList<Double>();
 public void record(double value){if(!Double.isNaN(value)&&!Double.isInfinite(value))values.add(value);}
 public int size(){return values.size();}
 public List<Double> snapshot(){return Collections.unmodifiableList(new ArrayList<Double>(values));}
 public double mean(){if(values.isEmpty())return 0.0D;double sum=0.0D;for(Double value:values)sum+=value;return sum/values.size();}
 public void reset(){values.clear();}
 public RotationConsistencySnapshot createSnapshot(){return new RotationConsistencySnapshot(snapshot());}
 public RotationConsistencyResult analyze(RotationConsistencySettings settings){return new RotationConsistencyAnalysisService().analyze(createSnapshot(),settings);}
}