package com.alpharip.staffmod.clickdistributionanalyzer;

/** Analysis and caller-provided analysis timestamp. */
public final class DistributionHistoryEntry {private final DistributionAnalysis analysis;private final long time;public DistributionHistoryEntry(DistributionAnalysis a,long t){analysis=a;time=t;}public DistributionAnalysis getAnalysis(){return analysis;}public long getAnalyzedAtMillis(){return time;}}
