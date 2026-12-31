package com.alpharip.staffmod.Prototypes.DailyMissions;
import java.util.Objects;
public final class MissionProgressKey {
 private final String missionId,dayKey;
 public MissionProgressKey(String missionId,String dayKey){if(missionId==null||dayKey==null)throw new IllegalArgumentException("Key values required");this.missionId=missionId;this.dayKey=dayKey;}
 public String getMissionId(){return missionId;} public String getDayKey(){return dayKey;}
 @Override public boolean equals(Object o){if(this==o)return true;if(!(o instanceof MissionProgressKey))return false;MissionProgressKey k=(MissionProgressKey)o;return missionId.equals(k.missionId)&&dayKey.equals(k.dayKey);}
 @Override public int hashCode(){return Objects.hash(missionId,dayKey);}
}