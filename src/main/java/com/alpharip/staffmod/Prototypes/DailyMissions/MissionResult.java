package com.alpharip.staffmod.Prototypes.DailyMissions;
public final class MissionResult {
 private final MissionResultCode code; private final String message; private final MissionProgress progress;
 public MissionResult(MissionResultCode code,String message,MissionProgress progress){if(code==null)throw new IllegalArgumentException("code");this.code=code;this.message=message==null?"":message;this.progress=progress;}
 public MissionResultCode getCode(){return code;} public String getMessage(){return message;} public MissionProgress getProgress(){return progress;} public boolean isAccepted(){return code==MissionResultCode.ACCEPTED;}
}