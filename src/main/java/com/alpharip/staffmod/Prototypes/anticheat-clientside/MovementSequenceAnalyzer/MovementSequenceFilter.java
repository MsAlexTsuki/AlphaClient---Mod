package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementSequenceAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Filters individual values by inclusive bounds, preserving source order. */
public final class MovementSequenceFilter {
 public List<Double> filter(MovementSequenceSnapshot snapshot,MovementSequenceQuery query){
  if(snapshot==null||query==null)throw new IllegalArgumentException("Snapshot and query are required.");List<Double> out=new ArrayList<Double>();
  for(Double v:snapshot.getValues()){if(query.getMinimum()!=null&&v<query.getMinimum())continue;if(query.getMaximum()!=null&&v>query.getMaximum())continue;out.add(v);}
  return Collections.unmodifiableList(out);
 }
}