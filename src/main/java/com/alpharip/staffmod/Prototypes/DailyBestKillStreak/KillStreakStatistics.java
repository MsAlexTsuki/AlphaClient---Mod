package com.alpharip.staffmod.prototypes.dailybestkillstreak;
/** Immutable aggregate totals across daily snapshots. */
public final class KillStreakStatistics {
 private final int days,kills,deaths,highestBest,highestCurrent;private final double averageBest;
 public KillStreakStatistics(int days,int kills,int deaths,int highestBest,int highestCurrent,double averageBest){this.days=days;this.kills=kills;this.deaths=deaths;this.highestBest=highestBest;this.highestCurrent=highestCurrent;this.averageBest=averageBest;}
 public int getDays(){return days;}public int getTotalKills(){return kills;}public int getTotalDeaths(){return deaths;}
 public int getHighestDailyBest(){return highestBest;}public int getHighestCurrentStreak(){return highestCurrent;}public double getAverageDailyBest(){return averageBest;}
}
