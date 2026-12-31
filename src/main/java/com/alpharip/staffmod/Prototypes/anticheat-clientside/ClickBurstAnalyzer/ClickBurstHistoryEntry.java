package com.alpharip.staffmod.clickburstanalyzer;

/** Completed analysis and caller-provided analysis timestamp. */
public final class ClickBurstHistoryEntry { private final ClickBurstAnalysis analysis; private final long analyzedAtMillis; public ClickBurstHistoryEntry(ClickBurstAnalysis a,long t){analysis=a;analyzedAtMillis=t;} public ClickBurstAnalysis getAnalysis(){return analysis;} public long getAnalyzedAtMillis(){return analyzedAtMillis;} }
