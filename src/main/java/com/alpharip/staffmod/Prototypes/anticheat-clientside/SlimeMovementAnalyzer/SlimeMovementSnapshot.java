package com.alpharip.staffmod.Prototypes.anticheat_clientside.SlimeMovementAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable defensive copy of finite observations in insertion order. */
public final class SlimeMovementSnapshot {
 private final List<Double> values;
 public SlimeMovementSnapshot(List<Double> values){List<Double> c=new ArrayList<Double>();if(values!=null)c.addAll(values);this.values=Collections.unmodifiableList(c);}
 public List<Double> getValues(){return values;}public int size(){return values.size();}
}