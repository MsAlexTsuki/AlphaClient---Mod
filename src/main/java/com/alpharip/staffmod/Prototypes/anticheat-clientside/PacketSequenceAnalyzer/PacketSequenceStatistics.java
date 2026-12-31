package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketSequenceAnalyzer;
/** Immutable counts and frequency summary for textual packet-type labels. */
public final class PacketSequenceStatistics {
 private final int totalObservations,uniqueTypes,mostFrequentCount;private final String mostFrequentType;
 public PacketSequenceStatistics(int totalObservations,int uniqueTypes,String mostFrequentType,int mostFrequentCount){this.totalObservations=totalObservations;this.uniqueTypes=uniqueTypes;this.mostFrequentType=mostFrequentType;this.mostFrequentCount=mostFrequentCount;}
 public int getTotalObservations(){return totalObservations;}public int getUniqueTypes(){return uniqueTypes;}public String getMostFrequentType(){return mostFrequentType;}public int getMostFrequentCount(){return mostFrequentCount;}
}