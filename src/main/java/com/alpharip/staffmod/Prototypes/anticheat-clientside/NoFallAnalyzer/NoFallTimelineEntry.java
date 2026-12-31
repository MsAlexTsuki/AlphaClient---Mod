package com.alpharip.staffmod.Prototypes.anticheat_clientside.NoFallAnalyzer;
/** Immutable indexed timeline entry retaining the supplied timestamp and event flags. */
public final class NoFallTimelineEntry {
 private final int index;private final long timestampMillis;private final double fallDistance;private final boolean landed,damageReported;
 public NoFallTimelineEntry(int index,NoFallAnalyzer.FallObservation o){this.index=index;this.timestampMillis=o.getTimestampMillis();this.fallDistance=o.getFallDistance();this.landed=o.isLanded();this.damageReported=o.isDamageReported();}
 public int getIndex(){return index;}public long getTimestampMillis(){return timestampMillis;}public double getFallDistance(){return fallDistance;}public boolean isLanded(){return landed;}public boolean isDamageReported(){return damageReported;}
}