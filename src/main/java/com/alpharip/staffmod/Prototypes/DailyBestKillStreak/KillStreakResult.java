package com.alpharip.staffmod.prototypes.dailybestkillstreak;
/** Typed service outcome. */
public final class KillStreakResult {
 private final KillStreakResultCode code;private final String message;private final DailyKillStreak snapshot;
 public KillStreakResult(KillStreakResultCode code,String message,DailyKillStreak snapshot){this.code=code;this.message=message;this.snapshot=snapshot;}
 public KillStreakResultCode getCode(){return code;}public String getMessage(){return message;}public DailyKillStreak getSnapshot(){return snapshot;}
 public boolean isAccepted(){return code==KillStreakResultCode.ACCEPTED;}
}
