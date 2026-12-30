package com.alpharip.staffmod.clickconsistencianalyzer;

/** Associates one analysis with its caller-supplied analysis timestamp. */
public final class ClickConsistencyHistoryEntry {private final ClickConsistencyAnalysis analysis;private final long analyzedAtMillis;public ClickConsistencyHistoryEntry(ClickConsistencyAnalysis a,long t){analysis=a;analyzedAtMillis=t;}public ClickConsistencyAnalysis getAnalysis(){return analysis;}public long getAnalyzedAtMillis(){return analyzedAtMillis;}}
