package com.alpharip.staffmod.staffops.ideas;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class MovementAnalysisEngine {
 public MovementAnalysisResult analyze(MovementSnapshot snapshot,MovementValidation validation){
  List<MovementTransition> transitions=new ArrayList<MovementTransition>();List<Double> speeds=new ArrayList<Double>();int invalid=0,up=0,down=0,level=0;double total=0,horizontal=0,vertical=0;
  List<MovementAnalyzer.Sample> samples=snapshot.getSamples();
  for(int i=1;i<samples.size();i++){MovementAnalyzer.Sample a=samples.get(i-1),b=samples.get(i);long dt=b.getTimestampMillis()-a.getTimestampMillis();
   double dx=b.getX()-a.getX(),dy=b.getY()-a.getY(),dz=b.getZ()-a.getZ();double dist=Math.sqrt(dx*dx+dy*dy+dz*dz),hd=Math.sqrt(dx*dx+dz*dz);
   if(dt<=0){invalid++;continue;}double speed=dist/(dt/1000.0D);MovementVector vector=new MovementVector(dx,dy,dz);
   transitions.add(new MovementTransition(i-1,i,dt,vector,dist,hd,dy,speed));speeds.add(speed);total+=dist;horizontal+=hd;vertical+=dy;if(dy>0)up++;else if(dy<0)down++;else level++;
  }
  Collections.sort(speeds);int n=speeds.size();double sum=0;for(Double v:speeds)sum+=v;double median=n==0?0:(n%2==1?speeds.get(n/2):(speeds.get(n/2-1)+speeds.get(n/2))/2.0D);
  MovementStatistics stats=new MovementStatistics(samples.size(),n,invalid,up,down,level,total,horizontal,vertical,n==0?0:speeds.get(0),n==0?0:speeds.get(n-1),n==0?0:sum/n,median);
  return new MovementAnalysisResult(validation,stats,transitions);
 }
}