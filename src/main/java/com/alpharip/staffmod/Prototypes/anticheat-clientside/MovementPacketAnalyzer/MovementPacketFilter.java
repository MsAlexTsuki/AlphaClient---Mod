package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPacketAnalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Filters already-derived transitions; never changes the snapshot or analysis result. */
public final class MovementPacketFilter {
 public List<MovementPacketTransition> filter(MovementPacketStatistics stats,MovementPacketQuery q){
  if(stats==null||q==null)throw new IllegalArgumentException("Statistics and query are required.");
  List<MovementPacketTransition> out=new ArrayList<MovementPacketTransition>();
  for(MovementPacketTransition t:stats.getTransitions()){
   double d=t.getVector().getDistance();long ms=t.getVector().getElapsedMillis();
   if(q.getMinDistance()!=null&&d<q.getMinDistance()||q.getMaxDistance()!=null&&d>q.getMaxDistance())continue;
   if(q.getMinElapsed()!=null&&ms<q.getMinElapsed()||q.getMaxElapsed()!=null&&ms>q.getMaxElapsed())continue;
   out.add(t);
  }
  return Collections.unmodifiableList(out);
 }
}