package com.alpharip.staffmod.Prototypes.anticheat_clientside.PacketCounter;
/** Immutable descriptive counts for a snapshot of string entries. */
public final class PacketCounterStatistics {
 private final int entries,emptyValues,nonEmptyValues,totalKeyChars,totalValueChars,maximumValueLength;private final double averageValueLength;
 public PacketCounterStatistics(int entries,int emptyValues,int nonEmptyValues,int totalKeyChars,int totalValueChars,int maximumValueLength,double averageValueLength){this.entries=entries;this.emptyValues=emptyValues;this.nonEmptyValues=nonEmptyValues;this.totalKeyChars=totalKeyChars;this.totalValueChars=totalValueChars;this.maximumValueLength=maximumValueLength;this.averageValueLength=averageValueLength;}
 public int getEntries(){return entries;}public int getEmptyValues(){return emptyValues;}public int getNonEmptyValues(){return nonEmptyValues;}public int getTotalKeyCharacters(){return totalKeyChars;}public int getTotalValueCharacters(){return totalValueChars;}public int getMaximumValueLength(){return maximumValueLength;}public double getAverageValueLength(){return averageValueLength;}
}