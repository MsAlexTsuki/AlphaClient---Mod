package com.alpharip.staffmod.Prototypes.AppealAssignment;

import java.time.Instant;
public final class AppealAssignmentHistory {
 private final String assignmentId,actorId,detail; private final AppealAssignmentStatus from,to; private final Instant occurredAt;
 public AppealAssignmentHistory(String assignmentId,String actorId,AppealAssignmentStatus from,AppealAssignmentStatus to,String detail,Instant at){this.assignmentId=assignmentId;this.actorId=actorId;this.from=from;this.to=to;this.detail=detail;this.occurredAt=at;}
 public String getAssignmentId(){return assignmentId;} public String getActorId(){return actorId;} public AppealAssignmentStatus getFrom(){return from;} public AppealAssignmentStatus getTo(){return to;} public String getDetail(){return detail;} public Instant getOccurredAt(){return occurredAt;}
}
