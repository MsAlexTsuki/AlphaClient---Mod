package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable defensive snapshot preserving source order. */
public final class RotationSnapshot {
 private final List<RotationAnalyzer.Delta> deltas;
 public RotationSnapshot(List<RotationAnalyzer.Delta> values){List<RotationAnalyzer.Delta> c=new ArrayList<RotationAnalyzer.Delta>();if(values!=null)for(RotationAnalyzer.Delta d:values)if(d!=null)c.add(d);deltas=Collections.unmodifiableList(c);}
 public List<RotationAnalyzer.Delta> getDeltas(){return deltas;} public int size(){return deltas.size();}
}