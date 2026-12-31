package com.alpharip.staffmod.prototypes.anticheatclientside.icemovementanalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable defensive copy retaining observation insertion order. */
public final class IceMovementSnapshot {
 private final List<Double> values;
 public IceMovementSnapshot(List<Double> values){this.values=Collections.unmodifiableList(values==null?new ArrayList<Double>():new ArrayList<Double>(values));}
 public List<Double> getValues(){return values;}public int size(){return values.size();}
}