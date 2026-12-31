package com.alpharip.staffmod.prototypes.dailybestkillstreak;
import java.time.LocalDate;
/** Internal mutable accumulator; snapshots are immutable. */
final class KillStreakSession {
 final String subjectId; final LocalDate date; int current,best,kills,deaths; long updatedAt;
 KillStreakSession(String id,LocalDate date,DailyKillStreak old){subjectId=id;this.date=date;if(old!=null){current=old.getCurrentStreak();best=old.getBestStreak();kills=old.getKills();deaths=old.getDeaths();updatedAt=old.getUpdatedAt();}}
 DailyKillStreak snapshot(long timestamp){return new DailyKillStreak(subjectId,date,current,best,kills,deaths,Math.max(updatedAt,timestamp));}
}
