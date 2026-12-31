package com.alpharip.staffmod.Prototypes.anticheat_clientside.NoFallAnalyzer;
/** Inclusive timestamp interval. */
public final class NoFallTimeWindow {
 private final long startMillis,endMillis;public NoFallTimeWindow(long startMillis,long endMillis){if(startMillis>endMillis)throw new IllegalArgumentException("Invalid time window.");this.startMillis=startMillis;this.endMillis=endMillis;}
 public long getStartMillis(){return startMillis;}public long getEndMillis(){return endMillis;}
}