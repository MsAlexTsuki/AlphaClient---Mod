package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketOrderAnalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Immutable defensive copy preserving the supplied sequence order. */
public final class PacketOrderSnapshot {
 private final List<Long> sequenceNumbers;
 public PacketOrderSnapshot(List<Long> values){this.sequenceNumbers=Collections.unmodifiableList(new ArrayList<Long>(values==null?Collections.<Long>emptyList():values));}
 public List<Long> getSequenceNumbers(){return sequenceNumbers;}public int size(){return sequenceNumbers.size();}public boolean isEmpty(){return sequenceNumbers.isEmpty();}
}