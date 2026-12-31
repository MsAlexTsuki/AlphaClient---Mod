package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementSequenceAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable defensive copy of scalar samples, retaining insertion order. */
public final class MovementSequenceSnapshot {
 private final List<Double> values;
 public MovementSequenceSnapshot(List<Double> values){this.values=Collections.unmodifiableList(new ArrayList<Double>(values==null?Collections.<Double>emptyList():values));}
 public List<Double> getValues(){return values;}public int size(){return values.size();}public boolean isEmpty(){return values.isEmpty();}
}