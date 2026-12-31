package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketGapAnalyzer;
/** Descriptive statistics over the textual observation collection. */
public final class PacketGapStatistics {
 private final int count,uniqueCount,duplicateCount,totalCharacters,minimumLength,maximumLength;private final double averageLength;
 public PacketGapStatistics(int count,int uniqueCount,int duplicateCount,int totalCharacters,int minimumLength,int maximumLength,double averageLength){this.count=count;this.uniqueCount=uniqueCount;this.duplicateCount=duplicateCount;this.totalCharacters=totalCharacters;this.minimumLength=minimumLength;this.maximumLength=maximumLength;this.averageLength=averageLength;}
 public int getCount(){return count;}public int getUniqueCount(){return uniqueCount;}public int getDuplicateCount(){return duplicateCount;}public int getTotalCharacters(){return totalCharacters;}public int getMinimumLength(){return minimumLength;}public int getMaximumLength(){return maximumLength;}public double getAverageLength(){return averageLength;}
}