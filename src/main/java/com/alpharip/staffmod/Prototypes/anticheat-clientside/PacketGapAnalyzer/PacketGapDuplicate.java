package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketGapAnalyzer;
/** Immutable duplicate-value finding with first and repeated positions. */
public final class PacketGapDuplicate {
 private final String value;private final int firstIndex,repeatedIndex;
 public PacketGapDuplicate(String value,int firstIndex,int repeatedIndex){this.value=value;this.firstIndex=firstIndex;this.repeatedIndex=repeatedIndex;}
 public String getValue(){return value;}public int getFirstIndex(){return firstIndex;}public int getRepeatedIndex(){return repeatedIndex;}
}