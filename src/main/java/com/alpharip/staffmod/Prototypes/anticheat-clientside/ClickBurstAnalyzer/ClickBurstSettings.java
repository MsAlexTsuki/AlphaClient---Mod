package com.alpharip.staffmod.clickburstanalyzer;

/** Immutable burst thresholds and resource limits. */
public final class ClickBurstSettings {
 private final long windowMillis; private final int minimumClicks,maximumSessionSamples,historyLimit; private final double minimumCps;
 public ClickBurstSettings(long window,int clicks,double cps,int max,int history){windowMillis=Math.max(1L,window);minimumClicks=Math.max(2,clicks);minimumCps=Double.isNaN(cps)||Double.isInfinite(cps)?1.0D:Math.max(0.0D,cps);maximumSessionSamples=Math.max(2,max);historyLimit=Math.max(1,history);}
 public static ClickBurstSettings defaults(){return new ClickBurstSettings(1000L,5,8.0D,10000,100);}
 public long getWindowMillis(){return windowMillis;} public int getMinimumClicks(){return minimumClicks;} public double getMinimumCps(){return minimumCps;} public int getMaximumSessionSamples(){return maximumSessionSamples;} public int getHistoryLimit(){return historyLimit;}
}
