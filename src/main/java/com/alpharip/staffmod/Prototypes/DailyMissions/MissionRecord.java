package com.alpharip.staffmod.Prototypes.DailyMissions;
public final class MissionRecord {
 private final String missionId,dayKey,action; private final int amount,resultingProgress; private final long timestamp;
 public MissionRecord(String missionId,String dayKey,String action,int amount,int resultingProgress,long timestamp){
  if(missionId==null||dayKey==null||action==null||amount<0||resultingProgress<0||timestamp<0)throw new IllegalArgumentException("Invalid mission record");
  this.missionId=missionId;this.dayKey=dayKey;this.action=action;this.amount=amount;this.resultingProgress=resultingProgress;this.timestamp=timestamp;
 }
 public String getMissionId(){return missionId;} public String getDayKey(){return dayKey;} public String getAction(){return action;} public int getAmount(){return amount;} public int getResultingProgress(){return resultingProgress;} public long getTimestamp(){return timestamp;}
}