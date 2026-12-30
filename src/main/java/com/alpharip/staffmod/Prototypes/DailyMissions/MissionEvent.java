package com.alpharip.staffmod.Prototypes.DailyMissions;
public final class MissionEvent {
 private final String type,missionId,message; private final long timestamp;
 public MissionEvent(String type,String missionId,String message,long timestamp){this.type=type==null?"UNKNOWN":type;this.missionId=missionId==null?"":missionId;this.message=message==null?"":message;this.timestamp=timestamp;}
 public String getType(){return type;} public String getMissionId(){return missionId;} public String getMessage(){return message;} public long getTimestamp(){return timestamp;}
}