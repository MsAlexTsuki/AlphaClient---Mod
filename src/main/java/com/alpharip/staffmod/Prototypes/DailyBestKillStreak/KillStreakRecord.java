package com.alpharip.staffmod.prototypes.dailybestkillstreak;
import java.time.LocalDate;
/** Immutable individual kill/death observation. */
public final class KillStreakRecord {
 public enum Action{KILL,DEATH}
 private final String subjectId;private final LocalDate date;private final Action action;private final int current,best;private final long timestamp;
 public KillStreakRecord(String id,LocalDate date,Action action,int current,int best,long timestamp){
  this.subjectId=KillStreakValidator.requireText(id,"subjectId");
  if(date==null||action==null||current<0||best<current||timestamp<0)throw new IllegalArgumentException("Invalid event record");
  this.date=date;this.action=action;this.current=current;this.best=best;this.timestamp=timestamp;
 }
 public String getSubjectId(){return subjectId;}public LocalDate getDate(){return date;}public Action getAction(){return action;}
 public int getCurrentStreak(){return current;}public int getBestStreak(){return best;}public long getTimestamp(){return timestamp;}
}
