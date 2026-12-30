package com.alpharip.staffmod.detectioncenter.investigationassistant;
/** Immutable filter criteria for searching DetectionInvestigationAssistant records. */
public final class InvestigationAssistantQuery {
 private final String kind,contains; private final long fromMillis,toMillis;
 public InvestigationAssistantQuery(String kind,String contains,long fromMillis,long toMillis){
  if(fromMillis>=0L&&toMillis>=0L&&fromMillis>toMillis)throw new IllegalArgumentException("fromMillis must not exceed toMillis");
  this.kind=blank(kind)?null:kind.trim();this.contains=blank(contains)?null:contains.toLowerCase(java.util.Locale.ROOT);this.fromMillis=fromMillis;this.toMillis=toMillis;
 }
 public static InvestigationAssistantQuery all(){return new InvestigationAssistantQuery(null,null,-1L,-1L);}
 public boolean matches(InvestigationAssistantRecord record){
  if(record==null)return false;
  if(kind!=null&&!kind.equalsIgnoreCase(record.getKind()))return false;
  if(fromMillis>=0L&&record.getTimestampMillis()<fromMillis)return false;
  if(toMillis>=0L&&record.getTimestampMillis()>toMillis)return false;
  return contains==null||record.getPayload().toLowerCase(java.util.Locale.ROOT).contains(contains);
 }
 private static boolean blank(String s){return s==null||s.trim().isEmpty();}
}