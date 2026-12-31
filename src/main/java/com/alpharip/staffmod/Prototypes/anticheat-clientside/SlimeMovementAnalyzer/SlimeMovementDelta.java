package com.alpharip.staffmod.Prototypes.anticheat_clientside.SlimeMovementAnalyzer;
/** Raw arithmetic difference between two consecutive indexed observations. */
public final class SlimeMovementDelta {
 private final int fromIndex,toIndex;private final double before,after,difference;
 public SlimeMovementDelta(SlimeMovementSample before,SlimeMovementSample after){fromIndex=before.getIndex();toIndex=after.getIndex();this.before=before.getValue();this.after=after.getValue();difference=this.after-this.before;}
 public int getFromIndex(){return fromIndex;}public int getToIndex(){return toIndex;}public double getBefore(){return before;}public double getAfter(){return after;}public double getDifference(){return difference;}
}