package com.alpharip.staffmod.staffops.ideas;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class LiquidMovementFilter {
 public List<Double> filter(LiquidMovementSnapshot snapshot,LiquidMovementQuery query){
  List<Double> out=new ArrayList<Double>();if(snapshot==null||query==null)return Collections.unmodifiableList(out);
  for(Double v:snapshot.getValues()){if(v==null)continue;if(query.getMinimum()!=null&&v<query.getMinimum())continue;if(query.getMaximum()!=null&&v>query.getMaximum())continue;
   if(query.getSign()<0&&v>=0||query.getSign()==0&&v!=0||query.getSign()>0&&v<=0)continue;out.add(v);}
  return Collections.unmodifiableList(out);
 }
}