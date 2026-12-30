package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketSequenceAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable defensive copy preserving observation order. */
public final class PacketSequenceSnapshot {
 private final List<String> observations;
 public PacketSequenceSnapshot(List<String> values){observations=Collections.unmodifiableList(new ArrayList<String>(values==null?Collections.<String>emptyList():values));}
 public List<String> getObservations(){return observations;}public int size(){return observations.size();}public boolean isEmpty(){return observations.isEmpty();}
}