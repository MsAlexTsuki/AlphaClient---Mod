package com.alpharip.staffmod.Prototypes.AppealEscalation;
public final class AppealEscalationQuery {
 private final String appealId,reviewer,creator,text;private final AppealEscalationStatus status;private final AppealEscalationPriority priority;
 public AppealEscalationQuery(String appealId,String reviewer,String creator,String text,AppealEscalationStatus status,AppealEscalationPriority priority){
  this.appealId=clean(appealId);this.reviewer=clean(reviewer);this.creator=clean(creator);this.text=clean(text);this.status=status;this.priority=priority;
 }
 private static String clean(String s){return s==null?"":s.trim().toLowerCase(java.util.Locale.ROOT);}
 public String getAppealId(){return appealId;}public String getReviewer(){return reviewer;}public String getCreator(){return creator;}public String getText(){return text;}
 public AppealEscalationStatus getStatus(){return status;}public AppealEscalationPriority getPriority(){return priority;}
}
