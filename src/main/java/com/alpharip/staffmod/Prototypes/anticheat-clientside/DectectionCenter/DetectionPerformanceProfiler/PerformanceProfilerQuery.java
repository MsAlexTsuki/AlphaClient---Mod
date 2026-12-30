package com.alpharip.staffmod.detectioncenter.performanceprofiler;
/** Immutable filter criteria for searching DetectionPerformanceProfiler records. */
public final class PerformanceProfilerQuery {
 private final String kind,contains; private final long fromMillis,toMillis;
 public PerformanceProfilerQuery(String kind,String contains,long fromMillis,long toMillis){
  if(fromMillis>=0L&&toMillis>=0L&&fromMillis>toMillis)throw new IllegalArgumentException("fromMillis must not exceed toMillis");
  this.kind=blank(kind)?null:kind.trim();this.contains=blank(contains)?null:contains.toLowerCase(java.util.Locale.ROOT);this.fromMillis=fromMillis;this.toMillis=toMillis;
 }
 public static PerformanceProfilerQuery all(){return new PerformanceProfilerQuery(null,null,-1L,-1L);}
 public boolean matches(PerformanceProfilerRecord record){
  if(record==null)return false;
  if(kind!=null&&!kind.equalsIgnoreCase(record.getKind()))return false;
  if(fromMillis>=0L&&record.getTimestampMillis()<fromMillis)return false;
  if(toMillis>=0L&&record.getTimestampMillis()>toMillis)return false;
  return contains==null||record.getPayload().toLowerCase(java.util.Locale.ROOT).contains(contains);
 }
 private static boolean blank(String s){return s==null||s.trim().isEmpty();}
}