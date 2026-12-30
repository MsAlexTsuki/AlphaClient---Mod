package com.alpharip.staffmod.detectioncenter.thresholdsimulator;
/** Immutable filter criteria for searching DetectionThresholdSimulator records. */
public final class ThresholdSimulatorQuery {
 private final String kind,contains; private final long fromMillis,toMillis;
 public ThresholdSimulatorQuery(String kind,String contains,long fromMillis,long toMillis){
  if(fromMillis>=0L&&toMillis>=0L&&fromMillis>toMillis)throw new IllegalArgumentException("fromMillis must not exceed toMillis");
  this.kind=blank(kind)?null:kind.trim();this.contains=blank(contains)?null:contains.toLowerCase(java.util.Locale.ROOT);this.fromMillis=fromMillis;this.toMillis=toMillis;
 }
 public static ThresholdSimulatorQuery all(){return new ThresholdSimulatorQuery(null,null,-1L,-1L);}
 public boolean matches(ThresholdSimulatorRecord record){
  if(record==null)return false;
  if(kind!=null&&!kind.equalsIgnoreCase(record.getKind()))return false;
  if(fromMillis>=0L&&record.getTimestampMillis()<fromMillis)return false;
  if(toMillis>=0L&&record.getTimestampMillis()>toMillis)return false;
  return contains==null||record.getPayload().toLowerCase(java.util.Locale.ROOT).contains(contains);
 }
 private static boolean blank(String s){return s==null||s.trim().isEmpty();}
}