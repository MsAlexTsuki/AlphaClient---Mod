package com.alpharip.staffmod.clickrhythmanalyzer;
/** Analysis plus caller-supplied history timestamp. */
public final class RhythmHistoryEntry {private final RhythmAnalysis analysis;private final long recordedAtMillis;public RhythmHistoryEntry(RhythmAnalysis a,long t){analysis=a;recordedAtMillis=t;}public RhythmAnalysis getAnalysis(){return analysis;}public long getRecordedAtMillis(){return recordedAtMillis;}}
