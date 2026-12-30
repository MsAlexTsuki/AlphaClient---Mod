package com.alpharip.staffmod.clickintervalanalyzer;
import java.util.ArrayList;import java.util.List;import java.util.Locale;
public final class ClickIntervalFilter {
 public List<ClickIntervalSession> filter(List<ClickIntervalSession> sessions,ClickIntervalQuery query){
  List<ClickIntervalSession> result=new ArrayList<ClickIntervalSession>();String needle=query==null?"":query.getIdContains();
  for(ClickIntervalSession session:sessions)if(session!=null&&session.getId()!=null&&(needle.isEmpty()||session.getId().toLowerCase(Locale.ROOT).contains(needle)))result.add(session);
  return result;
 }
}