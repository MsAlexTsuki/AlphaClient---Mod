package com.alpharip.staffmod.Prototypes.anticheat_clientside.StrafePatternAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable defensive copy of scalar observations, preserving insertion order. */
public final class StrafePatternSnapshot {
 private final List<Double> values;
 public StrafePatternSnapshot(List<Double> source){List<Double> copy=new ArrayList<Double>();if(source!=null)copy.addAll(source);values=Collections.unmodifiableList(copy);}
 public List<Double> getValues(){return values;}public int size(){return values.size();}
}