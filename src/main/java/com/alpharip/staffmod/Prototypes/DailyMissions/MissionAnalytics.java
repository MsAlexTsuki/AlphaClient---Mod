package com.alpharip.staffmod.Prototypes.DailyMissions;
import java.util.List;
public final class MissionAnalytics {
 public MissionStatistics calculate(List<MissionProgress> values){int total=0,done=0;if(values!=null)for(MissionProgress p:values)if(p!=null){total++;if(p.isCompleted())done++;}return new MissionStatistics(total,done);}
}