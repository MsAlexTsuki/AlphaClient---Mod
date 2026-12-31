package com.alpharip.staffmod.Prototypes.Back;
/** Immutable capacity and text-size limits. */
public final class BackSettings {
 private final int maxRecords,maxRecordLength,maxSearchResults;
 public BackSettings(){this(1000,4000,250);}
 public BackSettings(int maxRecords,int maxRecordLength,int maxSearchResults){if(maxRecords<1||maxRecordLength<1||maxSearchResults<1)throw new IllegalArgumentException("All limits must be positive");this.maxRecords=maxRecords;this.maxRecordLength=maxRecordLength;this.maxSearchResults=maxSearchResults;}
 public int getMaxRecords(){return maxRecords;} public int getMaxRecordLength(){return maxRecordLength;} public int getMaxSearchResults(){return maxSearchResults;}
}