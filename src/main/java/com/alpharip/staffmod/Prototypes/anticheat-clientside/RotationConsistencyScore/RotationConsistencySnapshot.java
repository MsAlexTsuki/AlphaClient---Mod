package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationConsistencyScore;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class RotationConsistencySnapshot {
 private final List<Double> values;
 public RotationConsistencySnapshot(List<Double> source){List<Double> copy=new ArrayList<Double>();if(source!=null)for(Double v:source)if(v!=null)copy.add(v);values=Collections.unmodifiableList(copy);}
 public List<Double> getValues(){return values;}public int size(){return values.size();}
}