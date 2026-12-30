package com.alpharip.staffmod.staffops.ideas;
import com.alpharip.staffmod.prototypes.anticheatclientside.hitdelayindicator.HitDelayAnalysisResult;
import com.alpharip.staffmod.prototypes.anticheatclientside.hitdelayindicator.HitDelayAnalysisService;
import com.alpharip.staffmod.prototypes.anticheatclientside.hitdelayindicator.HitDelaySnapshot;
/** Tracks elapsed time between caller-reported hits. */
public class HitDelayIndicator {
 private long lastHitMillis=-1L; private long lastIntervalMillis; private int hitsRecorded; private boolean intervalAvailable;
 public synchronized void recordHit(long timestampMillis){if(lastHitMillis>=0){lastIntervalMillis=Math.max(0L,timestampMillis-lastHitMillis);intervalAvailable=true;}lastHitMillis=timestampMillis;hitsRecorded++;}
 public synchronized long getLastIntervalMillis(){return lastIntervalMillis;}
 public synchronized int getHitsRecorded(){return hitsRecorded;}
 public synchronized HitDelaySnapshot snapshot(){return new HitDelaySnapshot(lastHitMillis,lastIntervalMillis,hitsRecorded,intervalAvailable);}
 public synchronized HitDelayAnalysisResult analyze(){return new HitDelayAnalysisService().analyze(snapshot());}
}