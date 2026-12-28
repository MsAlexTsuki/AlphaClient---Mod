package com.alpharip.staffmod.Prototypes.AimDecelerationAnalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.Comparator; import java.util.List;
/** Filters velocity samples and orders them chronologically. */
public final class AimVelocityFilter {
 private AimVelocityFilter(){}
 public static List<AimVelocitySample> apply(List<AimVelocitySample> input,AimVelocityQuery q){
  if(input==null||q==null)return Collections.emptyList();List<AimVelocitySample> out=new ArrayList<AimVelocitySample>();
  for(AimVelocitySample s:input){if(s==null)continue;if(q.getSourceId()!=null&&!q.getSourceId().equals(s.getSourceId()))continue;
   if(s.getTimestampMillis()<q.getStartMillis()||s.getTimestampMillis()>q.getEndMillis())continue;out.add(s);}
  Collections.sort(out,new Comparator<AimVelocitySample>(){@Override public int compare(AimVelocitySample a,AimVelocitySample b){int c=Long.compare(a.getTimestampMillis(),b.getTimestampMillis());return c!=0?c:a.getSourceId().compareTo(b.getSourceId());}});
  return Collections.unmodifiableList(out);
 }
}