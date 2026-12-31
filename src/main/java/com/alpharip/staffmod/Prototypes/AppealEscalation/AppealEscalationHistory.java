package com.alpharip.staffmod.Prototypes.AppealEscalation;
import java.util.*;
public final class AppealEscalationHistory {
 private final String escalationId;private final List<AppealEscalationEvent> events;
 public AppealEscalationHistory(String id,List<AppealEscalationEvent> events){if(id==null||id.trim().isEmpty())throw new IllegalArgumentException("Escalation ID required");escalationId=id.trim();this.events=Collections.unmodifiableList(new ArrayList<AppealEscalationEvent>(events==null?Collections.<AppealEscalationEvent>emptyList():events));}
 public String getEscalationId(){return escalationId;}public List<AppealEscalationEvent> getEvents(){return events;}public int size(){return events.size();}
}
