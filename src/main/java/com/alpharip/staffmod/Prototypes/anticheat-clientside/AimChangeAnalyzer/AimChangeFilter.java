package com.alpharip.staffmod.Prototypes.AimChangeAnalyzer;
import java.util.ArrayList; import java.util.Collections; import java.util.Comparator; import java.util.List;
/** Applies source/time constraints and chronological ordering. */
public final class AimChangeFilter {
 private AimChangeFilter(){}
 public static List<AimChangeSample> apply(List<AimChangeSample> input,AimChangeQuery query){
  if(input==null||query==null)return Collections.emptyList(); List<AimChangeSample> out=new ArrayList<AimChangeSample>();
  for(AimChangeSample s:input){if(s==null)continue;if(query.getSourceId()!=null&&!query.getSourceId().equals(s.getSourceId()))continue;
   if(s.getTimestampMillis()<query.getStartMillis()||s.getTimestampMillis()>query.getEndMillis())continue;out.add(s);}
  Collections.sort(out,new Comparator<AimChangeSample>(){@Override public int compare(AimChangeSample a,AimChangeSample b){int c=Long.compare(a.getTimestampMillis(),b.getTimestampMillis());return c!=0?c:a.getSourceId().compareTo(b.getSourceId());}});
  return Collections.unmodifiableList(out);
 }
}