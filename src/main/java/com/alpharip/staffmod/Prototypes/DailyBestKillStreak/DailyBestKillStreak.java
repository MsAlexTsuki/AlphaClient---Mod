package com.alpharip.staffmod.staffops.ideas;
import java.time.LocalDate;
/** Compatibility copy preserving the original idea API and behavior. */
public final class DailyBestKillStreak {
 private LocalDate day; private int currentStreak,bestStreak;
 public void startDay(LocalDate date){if(date!=null&&!date.equals(day)){day=date;currentStreak=0;bestStreak=0;}}
 public int recordKill(){currentStreak++;if(currentStreak>bestStreak)bestStreak=currentStreak;return currentStreak;}
 public void recordDeath(){currentStreak=0;}
 public LocalDate getDay(){return day;} public int getCurrentStreak(){return currentStreak;} public int getBestStreak(){return bestStreak;}
}
