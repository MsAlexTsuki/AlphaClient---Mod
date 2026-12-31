package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPatternLibrary;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable defensive copy preserving observation insertion order. */
public final class MovementPatternSnapshot {
 private final List<Double> values;
 public MovementPatternSnapshot(List<Double> values){this.values=Collections.unmodifiableList(new ArrayList<Double>(values==null?Collections.<Double>emptyList():values));}
 public List<Double> getValues(){return values;}public int size(){return values.size();}public boolean isEmpty(){return values.isEmpty();}
}