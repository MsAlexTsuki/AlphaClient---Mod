package com.alpharip.staffmod.autoclickpatterndetector;
/** Timestamped record of one analysis result. */
public final class ClickPatternHistoryEntry{
 private final long createdAt;private final int sampleCount;private final ClickPatternResult result;
 public ClickPatternHistoryEntry(long at,int count,ClickPatternResult r){createdAt=at;sampleCount=count;result=r;}
 public long getCreatedAtMillis(){return createdAt;}public int getSampleCount(){return sampleCount;}public ClickPatternResult getResult(){return result;}
}