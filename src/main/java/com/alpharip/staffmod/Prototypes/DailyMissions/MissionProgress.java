package com.alpharip.staffmod.Prototypes.DailyMissions;

/** Immutable progress snapshot for one mission and one local day. */
public final class MissionProgress {
 private final String missionId,dayKey; private final int progress,target; private final boolean completed; private final long updatedAt;
 public MissionProgress(String missionId,String dayKey,int progress,int target,long updatedAt){
  if(missionId==null||dayKey==null||progress<0||target<1||updatedAt<0)throw new IllegalArgumentException("Invalid progress");
  this.missionId=missionId;this.dayKey=dayKey;this.progress=Math.min(progress,target);this.target=target;this.completed=this.progress>=target;this.updatedAt=updatedAt;
 }
 public String getMissionId(){return missionId;} public String getDayKey(){return dayKey;} public int getProgress(){return progress;} public int getTarget(){return target;} public boolean isCompleted(){return completed;} public long getUpdatedAt(){return updatedAt;}
}