package com.alpharip.staffmod.prototypes.dailybestkillstreak;
import java.time.LocalDate;
/** Immutable counters for one subject on one calendar date. */
public final class DailyKillStreak {
 private final String subjectId; private final LocalDate date; private final int current,best,kills,deaths; private final long updatedAt;
 public DailyKillStreak(String subjectId,LocalDate date,int current,int best,int kills,int deaths,long updatedAt){
  this.subjectId=KillStreakValidator.requireText(subjectId,"subjectId");
  if(date==null||current<0||best<current||best>kills||kills<0||deaths<0||updatedAt<0)throw new IllegalArgumentException("Invalid daily counters");
  this.date=date;this.current=current;this.best=best;this.kills=kills;this.deaths=deaths;this.updatedAt=updatedAt;
 }
 public String getSubjectId(){return subjectId;} public LocalDate getDate(){return date;}
 public int getCurrentStreak(){return current;} public int getBestStreak(){return best;}
 public int getKills(){return kills;} public int getDeaths(){return deaths;} public long getUpdatedAt(){return updatedAt;}
}
