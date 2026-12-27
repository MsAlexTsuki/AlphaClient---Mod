package com.alpharip.staffmod.Prototypes.AccelerationAnalyzer;
import java.util.*;
public final class AccelerationFilter {
 private AccelerationFilter(){}
 public static List<AccelerationSample> bySource(List<AccelerationSample> input,String source){
  List<AccelerationSample> out=new ArrayList<AccelerationSample>();if(input!=null)for(AccelerationSample s:input)if(s!=null&&(source==null||source.trim().isEmpty()||source.equalsIgnoreCase(s.getSourceId())))out.add(s);
  return Collections.unmodifiableList(out);
 }
 public static List<AccelerationSample> between(List<AccelerationSample> input,long from,long to){
  if(from<0||to<from)throw new IllegalArgumentException("Invalid time range");List<AccelerationSample> out=new ArrayList<AccelerationSample>();
  if(input!=null)for(AccelerationSample s:input)if(s!=null&&s.getTimestamp()>=from&&s.getTimestamp()<=to)out.add(s);
  return Collections.unmodifiableList(out);
 }
}
