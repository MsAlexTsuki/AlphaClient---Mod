package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketSequenceAnalyzer;
/** Compares two textual observation snapshots without modifying either. */
public final class PacketSequenceComparator {
 public boolean hasSameSequence(PacketSequenceSnapshot first,PacketSequenceSnapshot second){if(first==null||second==null)throw new IllegalArgumentException("Both snapshots are required.");return first.getObservations().equals(second.getObservations());}
 public int getCommonPrefixLength(PacketSequenceSnapshot first,PacketSequenceSnapshot second){if(first==null||second==null)throw new IllegalArgumentException("Both snapshots are required.");int limit=Math.min(first.size(),second.size()),i=0;while(i<limit&&first.getObservations().get(i).equals(second.getObservations().get(i)))i++;return i;}
}