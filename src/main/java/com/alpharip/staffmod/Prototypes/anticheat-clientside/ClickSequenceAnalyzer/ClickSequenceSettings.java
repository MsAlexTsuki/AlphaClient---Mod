package com.alpharip.staffmod.prototypes.anticheat.clicksequence;
public final class ClickSequenceSettings {public final int minimumClicks,maximumClicks;public final long burstGapMillis;
 public ClickSequenceSettings(int min,int max,long gap){minimumClicks=Math.max(2,min);maximumClicks=Math.max(minimumClicks,max);burstGapMillis=Math.max(1,gap);}
 public static ClickSequenceSettings defaults(){return new ClickSequenceSettings(3,10000,60000);}}