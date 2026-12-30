package com.alpharip.staffmod.detectioncenter.investigationassistant;
import java.util.*;
/** Domain analytics for records produced by DetectionInvestigationAssistant. */
public final class InvestigationAssistantAnalytics {
 public static final class Report {
  private final int total,critical,distinctKinds; private final long firstTimestamp,lastTimestamp; private final double averagePayloadLength,numericAverage;
  private final Map<String,Integer> countsByKind;
  private Report(int total,int critical,int distinctKinds,long first,long last,double avgLength,double numericAverage,Map<String,Integer> counts){
   this.total=total;this.critical=critical;this.distinctKinds=distinctKinds;this.firstTimestamp=first;this.lastTimestamp=last;this.averagePayloadLength=avgLength;this.numericAverage=numericAverage;this.countsByKind=Collections.unmodifiableMap(new LinkedHashMap<String,Integer>(counts));
  }
  public int getTotal(){return total;} public int getCriticalCount(){return critical;} public int getDistinctKinds(){return distinctKinds;}
  public long getFirstTimestamp(){return firstTimestamp;} public long getLastTimestamp(){return lastTimestamp;}
  public double getAveragePayloadLength(){return averagePayloadLength;} public double getNumericAverage(){return numericAverage;}
  public Map<String,Integer> getCountsByKind(){return countsByKind;}
 }
 public Report analyze(List<InvestigationAssistantRecord> input){
  List<InvestigationAssistantRecord> records=input==null?Collections.<InvestigationAssistantRecord>emptyList():input;
  Map<String,Integer> counts=new LinkedHashMap<String,Integer>();int critical=0;long first=Long.MAX_VALUE,last=Long.MIN_VALUE,totalLength=0L;double numericTotal=0D;int numericCount=0;
  for(InvestigationAssistantRecord r:records){if(r==null)continue;Integer old=counts.get(r.getKind());counts.put(r.getKind(),old==null?1:old+1);
   String marker=(r.getKind()+" "+r.getPayload()).toUpperCase(Locale.ROOT);if(marker.contains("CRITICAL"))critical++;
   first=Math.min(first,r.getTimestampMillis());last=Math.max(last,r.getTimestampMillis());totalLength+=r.getPayload().length();
   try{double v=Double.parseDouble(r.getPayload().trim());if(!Double.isNaN(v)&&!Double.isInfinite(v)){numericTotal+=v;numericCount++;}}catch(NumberFormatException ignored){}
  }
  int count=records.size();return new Report(count,critical,counts.size(),count==0?-1L:first,count==0?-1L:last,count==0?0D:(double)totalLength/count,numericCount==0?0D:numericTotal/numericCount,counts);
 }
 public List<InvestigationAssistantRecord> newestFirst(List<InvestigationAssistantRecord> input){
  List<InvestigationAssistantRecord> copy=new ArrayList<InvestigationAssistantRecord>(input==null?Collections.<InvestigationAssistantRecord>emptyList():input);
  Collections.sort(copy,new Comparator<InvestigationAssistantRecord>(){public int compare(InvestigationAssistantRecord a,InvestigationAssistantRecord b){return Long.compare(b.getTimestampMillis(),a.getTimestampMillis());}});
  return Collections.unmodifiableList(copy);
 }
}