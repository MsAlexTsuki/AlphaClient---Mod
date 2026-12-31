package com.alpharip.staffmod.prototypes.dailybestkillstreak;
/** Immutable local retention limits. */
public final class KillStreakSettings {
 private final int maxSubjects,historyLimit,eventLogLimit;
 public KillStreakSettings(int maxSubjects,int historyLimit,int eventLogLimit){
  if(maxSubjects<1||historyLimit<1||eventLogLimit<1)throw new IllegalArgumentException("Limits must be positive");
  this.maxSubjects=maxSubjects;this.historyLimit=historyLimit;this.eventLogLimit=eventLogLimit;
 }
 public static KillStreakSettings defaults(){return new KillStreakSettings(500,1000,500);}
 public int getMaxSubjects(){return maxSubjects;} public int getHistoryLimit(){return historyLimit;} public int getEventLogLimit(){return eventLogLimit;}
}
