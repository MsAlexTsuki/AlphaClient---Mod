package com.alpharip.staffmod.prototypes.anticheatclientside.hitdelayindicator;
public final class HitDelayStatistics {
 private final int hitsRecorded;private final boolean hasLastHit,hasInterval;private final long lastHitMillis,lastIntervalMillis;
 public HitDelayStatistics(int hitsRecorded,boolean hasLastHit,long lastHitMillis,boolean hasInterval,long lastIntervalMillis){this.hitsRecorded=hitsRecorded;this.hasLastHit=hasLastHit;this.lastHitMillis=lastHitMillis;this.hasInterval=hasInterval;this.lastIntervalMillis=lastIntervalMillis;}
 public int getHitsRecorded(){return hitsRecorded;}public boolean hasLastHit(){return hasLastHit;}public long getLastHitMillis(){return lastHitMillis;}public boolean hasInterval(){return hasInterval;}public long getLastIntervalMillis(){return lastIntervalMillis;}
}