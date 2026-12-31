package com.alpharip.staffmod.Prototypes.AppealEvidenceViewer;
import java.util.*;
public final class EvidenceHistory {
 private final String evidenceId;private final List<EvidenceEvent> events;
 public EvidenceHistory(String id,List<EvidenceEvent> events){if(id==null||id.trim().isEmpty())throw new IllegalArgumentException("Evidence ID required");evidenceId=id;this.events=Collections.unmodifiableList(new ArrayList<EvidenceEvent>(events==null?Collections.<EvidenceEvent>emptyList():events));}
 public String getEvidenceId(){return evidenceId;}public List<EvidenceEvent> getEvents(){return events;}public int size(){return events.size();}
}
