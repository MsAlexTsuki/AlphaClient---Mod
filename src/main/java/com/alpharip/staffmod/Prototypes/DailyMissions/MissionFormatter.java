package com.alpharip.staffmod.Prototypes.DailyMissions;
public final class MissionFormatter {
 public String format(MissionDefinition d,MissionProgress p){if(d==null||p==null)return "Mission unavailable";return d.getTitle()+" — "+p.getProgress()+"/"+p.getTarget()+(p.isCompleted()?" (COMPLETED)":"");}
 public String formatStatistics(MissionStatistics s){return s.getCompleted()+"/"+s.getTotal()+" completed ("+String.format(java.util.Locale.ROOT,"%.1f",s.getCompletionRate()*100.0)+"%)";}
}