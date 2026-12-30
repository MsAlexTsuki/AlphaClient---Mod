package com.alpharip.staffmod.Prototypes.DailyMissions;
public final class MissionStatistics {
 private final int total,completed,incomplete; private final double completionRate;
 public MissionStatistics(int total,int completed){this.total=total;this.completed=completed;this.incomplete=Math.max(0,total-completed);this.completionRate=total==0?0.0:(double)completed/total;}
 public int getTotal(){return total;} public int getCompleted(){return completed;} public int getIncomplete(){return incomplete;} public double getCompletionRate(){return completionRate;}
}