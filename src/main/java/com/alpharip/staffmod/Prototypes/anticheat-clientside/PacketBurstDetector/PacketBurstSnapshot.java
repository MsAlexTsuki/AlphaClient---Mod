package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketBurstDetector;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable defensive copy of recorded non-negative packet counts. */
public final class PacketBurstSnapshot {
 private final List<Integer> counts;
 public PacketBurstSnapshot(List<Integer> counts){this.counts=Collections.unmodifiableList(new ArrayList<Integer>(counts==null?Collections.<Integer>emptyList():counts));}
 public List<Integer> getCounts(){return counts;}public int size(){return counts.size();}public boolean isEmpty(){return counts.isEmpty();}
}