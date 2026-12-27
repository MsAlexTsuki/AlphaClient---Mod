package com.alpharip.staffmod.Prototypes.AppealHeadsUpAlert;
import java.util.Objects;

/** Immutable appeal alert data. Read state is stored by the repository. */
public final class AppealAlert {
 private final String id, caseId, summary, sourceId;
 private final long createdAt;
 private final AppealAlertPriority priority;
 public AppealAlert(String id,String caseId,String summary,String sourceId,long createdAt,AppealAlertPriority priority){
  this.id=AppealAlertValidator.required(id,"id");this.caseId=AppealAlertValidator.required(caseId,"caseId");this.summary=AppealAlertValidator.required(summary,"summary");
  this.sourceId=sourceId==null?"":sourceId.trim();if(createdAt<0)throw new IllegalArgumentException("createdAt must be non-negative");this.createdAt=createdAt;this.priority=priority==null?AppealAlertPriority.NORMAL:priority;
 }
 public String getId(){return id;} public String getCaseId(){return caseId;} public String getSummary(){return summary;} public String getSourceId(){return sourceId;} public long getCreatedAt(){return createdAt;} public AppealAlertPriority getPriority(){return priority;}
 @Override public boolean equals(Object o){if(this==o)return true;if(!(o instanceof AppealAlert))return false;AppealAlert a=(AppealAlert)o;return id.equals(a.id);}
 @Override public int hashCode(){return Objects.hash(id);}
}
