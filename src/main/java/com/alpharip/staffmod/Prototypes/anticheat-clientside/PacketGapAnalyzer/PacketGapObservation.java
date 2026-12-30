package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketGapAnalyzer;
/** Immutable observation with its zero-based position in the original sequence. */
public final class PacketGapObservation {
 private final int index;private final String value;
 public PacketGapObservation(int index,String value){this.index=index;this.value=value;}
 public int getIndex(){return index;}public String getValue(){return value;}
}