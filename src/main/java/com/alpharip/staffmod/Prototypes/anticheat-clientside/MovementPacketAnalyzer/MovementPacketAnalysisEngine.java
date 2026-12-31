package com.alpharip.staffmod.Prototypes.anticheat_clientside.MovementPacketAnalyzer;
import java.util.ArrayList; import java.util.List;
/** Computes adjacent-position metrics without reordering or mutating samples. */
public final class MovementPacketAnalysisEngine {
 public MovementPacketStatistics analyze(MovementPacketSnapshot snapshot){
  List<MovementPacketTransition> transitions=new ArrayList<MovementPacketTransition>();
  int invalid=0,nonfinite=0; double total=0,horizontal=0,speedTotal=0,max=0,maxSpeed=0; int valid=0,speedCount=0;
  List<MovementPacketAnalyzer.PositionSample> samples=snapshot.getSamples();
  for(int i=1;i<samples.size();i++){
   MovementPacketAnalyzer.PositionSample a=samples.get(i-1),b=samples.get(i);
   if(a==null||b==null){invalid++;continue;}
   long elapsed=b.timestampMillis-a.timestampMillis;
   if(elapsed<=0){invalid++;continue;}
   double dx=b.x-a.x,dy=b.y-a.y,dz=b.z-a.z;
   if(!Double.isFinite(dx)||!Double.isFinite(dy)||!Double.isFinite(dz)){nonfinite++;continue;}
   MovementPacketVector v=new MovementPacketVector(dx,dy,dz,elapsed);
   if(!Double.isFinite(v.getDistance())||!Double.isFinite(v.getHorizontalDistance())){nonfinite++;continue;}
   transitions.add(new MovementPacketTransition(i-1,i,a.timestampMillis,b.timestampMillis,v));
   total+=v.getDistance();horizontal+=v.getHorizontalDistance();max=Math.max(max,v.getDistance());valid++;
   double s=v.getSpeedPerSecond(); if(Double.isFinite(s)){speedTotal+=s;maxSpeed=Math.max(maxSpeed,s);speedCount++;}
  }
  return new MovementPacketStatistics(samples.size(),valid,invalid,nonfinite,total,valid==0?0:total/valid,max,valid==0?0:horizontal/valid,speedCount==0?Double.NaN:speedTotal/speedCount,speedCount==0?Double.NaN:maxSpeed,transitions);
 }
}