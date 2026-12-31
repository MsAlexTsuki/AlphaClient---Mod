package com.alpharip.staffmod.Prototypes.anticheat_clientside.RotationConsistencyScore;
/** Difference between adjacent recorded values; not a physical rotation delta. */
public final class RotationConsistencyChange {
 private final int fromIndex,toIndex;private final double before,after,change;
 public RotationConsistencyChange(int fromIndex,int toIndex,double before,double after){this.fromIndex=fromIndex;this.toIndex=toIndex;this.before=before;this.after=after;this.change=after-before;}
 public int getFromIndex(){return fromIndex;}public int getToIndex(){return toIndex;}public double getBefore(){return before;}public double getAfter(){return after;}public double getChange(){return change;}
}