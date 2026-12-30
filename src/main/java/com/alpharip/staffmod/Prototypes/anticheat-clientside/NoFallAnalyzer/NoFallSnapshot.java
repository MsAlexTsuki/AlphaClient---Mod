package com.alpharip.staffmod.Prototypes.anticheat_clientside.NoFallAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable defensive copy of fall observations in insertion order. */
public final class NoFallSnapshot {
 private final List<NoFallAnalyzer.FallObservation> observations;
 public NoFallSnapshot(List<NoFallAnalyzer.FallObservation> observations){this.observations=Collections.unmodifiableList(new ArrayList<NoFallAnalyzer.FallObservation>(observations==null?Collections.<NoFallAnalyzer.FallObservation>emptyList():observations));}
 public List<NoFallAnalyzer.FallObservation> getObservations(){return observations;}public int size(){return observations.size();}public boolean isEmpty(){return observations.isEmpty();}
}