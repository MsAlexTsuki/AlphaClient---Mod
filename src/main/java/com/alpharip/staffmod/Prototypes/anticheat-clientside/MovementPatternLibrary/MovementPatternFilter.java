package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPatternLibrary;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Selects values within optional inclusive bounds, preserving source order. */
public final class MovementPatternFilter {
 public List<Double> filter(MovementPatternSnapshot snapshot,MovementPatternQuery query){
  if(snapshot==null||query==null)throw new IllegalArgumentException("Snapshot and query are required.");List<Double> result=new ArrayList<Double>();
  for(Double v:snapshot.getValues()){if(query.getMinimum()!=null&&v<query.getMinimum())continue;if(query.getMaximum()!=null&&v>query.getMaximum())continue;result.add(v);}
  return Collections.unmodifiableList(result);
 }
}