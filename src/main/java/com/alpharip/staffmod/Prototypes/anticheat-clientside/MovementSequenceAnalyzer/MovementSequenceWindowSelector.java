package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementSequenceAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Selects a validated index window without changing the source snapshot. */
public final class MovementSequenceWindowSelector {
 public List<Double> select(MovementSequenceSnapshot snapshot,MovementSequenceWindow window){
  if(snapshot==null||window==null)throw new IllegalArgumentException("Snapshot and window are required.");
  if(window.getEndExclusive()>snapshot.size())throw new IllegalArgumentException("Window exceeds snapshot size.");
  return Collections.unmodifiableList(new ArrayList<Double>(snapshot.getValues().subList(window.getStartInclusive(),window.getEndExclusive())));
 }
}