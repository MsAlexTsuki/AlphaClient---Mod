package com.alpharip.staffmod.Prototypes.AppealEscalation;
/** Request to escalate an existing appeal. Identity must originate from a trusted host session. */
public final class AppealEscalationRequest {
 private final String appealId,reason,actorId,targetReviewer; private final AppealEscalationPriority priority;
 public AppealEscalationRequest(String appealId,String reason,String actorId,String targetReviewer,AppealEscalationPriority priority){
  this.appealId=appealId;this.reason=reason;this.actorId=actorId;this.targetReviewer=targetReviewer;this.priority=priority;
 }
 public String getAppealId(){return appealId;} public String getReason(){return reason;} public String getActorId(){return actorId;}
 public String getTargetReviewer(){return targetReviewer;} public AppealEscalationPriority getPriority(){return priority;}
}
