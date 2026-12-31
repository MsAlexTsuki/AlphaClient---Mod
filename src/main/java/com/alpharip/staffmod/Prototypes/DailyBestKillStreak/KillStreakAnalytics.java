package com.alpharip.staffmod.prototypes.dailybestkillstreak;
import java.util.List;
/** Pure aggregation over caller-provided daily records. */
public final class KillStreakAnalytics {
 public KillStreakStatistics calculate(List<DailyKillStreak> days){
  int kills=0,deaths=0,best=0,current=0,count=0;long sum=0;
  if(days!=null)for(DailyKillStreak d:days)if(d!=null){count++;kills+=d.getKills();deaths+=d.getDeaths();best=Math.max(best,d.getBestStreak());current=Math.max(current,d.getCurrentStreak());sum+=d.getBestStreak();}
  return new KillStreakStatistics(count,kills,deaths,best,current,count==0?0.0:(double)sum/count);
 }
}
