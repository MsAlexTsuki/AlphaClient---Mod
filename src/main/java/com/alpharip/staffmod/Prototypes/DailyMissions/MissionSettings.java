package com.alpharip.staffmod.Prototypes.DailyMissions;

/** Immutable limits and behavior settings. */
public final class MissionSettings {
 private final int maxDefinitions,maxProgressPerMission,maxHistory;
 public MissionSettings(){this(100,100000,500);}
 public MissionSettings(int maxDefinitions,int maxProgressPerMission,int maxHistory){
  if(maxDefinitions<1||maxProgressPerMission<1||maxHistory<1)throw new IllegalArgumentException("Limits must be positive");
  this.maxDefinitions=maxDefinitions;this.maxProgressPerMission=maxProgressPerMission;this.maxHistory=maxHistory;
 }
 public int getMaxDefinitions(){return maxDefinitions;} public int getMaxProgressPerMission(){return maxProgressPerMission;} public int getMaxHistory(){return maxHistory;}
}