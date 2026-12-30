package com.alpharip.staffmod.prototypes.anticheatclientside.hitdelayindicator;
public final class HitDelaySnapshot {
 private final long lastHitMillis,lastIntervalMillis; private final int hitsRecorded; private final boolean intervalAvailable;
 public HitDelaySnapshot(long lastHitMillis,long lastIntervalMillis,int hitsRecorded,boolean intervalAvailable){this.lastHitMillis=lastHitMillis;this.lastIntervalMillis=lastIntervalMillis;this.hitsRecorded=hitsRecorded;this.intervalAvailable=intervalAvailable;}
 public long getLastHitMillis(){return lastHitMillis;} public long getLastIntervalMillis(){return lastIntervalMillis;} public int getHitsRecorded(){return hitsRecorded;} public boolean isIntervalAvailable(){return intervalAvailable;}
}