package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketGapAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable defensive copy preserving observation order. */
public final class PacketGapSnapshot {
 private final List<String> observations;
 public PacketGapSnapshot(List<String> values){this.observations=Collections.unmodifiableList(new ArrayList<String>(values==null?Collections.<String>emptyList():values));}
 public List<String> getObservations(){return observations;}public int size(){return observations.size();}public boolean isEmpty(){return observations.isEmpty();}
}