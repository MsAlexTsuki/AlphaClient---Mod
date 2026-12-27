package com.alpharip.staffmod.Prototypes.AppealEscalation;
import java.util.*;
/** Synchronized process-local store. Update requires the exact current snapshot to avoid lost updates. */
public final class InMemoryAppealEscalationRepository implements AppealEscalationRepository {
 private final Map<String,AppealEscalationEntry> entries=new LinkedHashMap<String,AppealEscalationEntry>();
 private final Map<String,List<AppealEscalationEvent>> events=new HashMap<String,List<AppealEscalationEvent>>();
 public synchronized boolean create(AppealEscalationEntry e,AppealEscalationEvent event){
  if(e==null||event==null||entries.containsKey(e.getId())||!e.getId().equals(event.getEscalationId()))return false;
  entries.put(e.getId(),e);List<AppealEscalationEvent> list=new ArrayList<AppealEscalationEvent>();list.add(event);events.put(e.getId(),list);return true;
 }
 public synchronized AppealEscalationEntry findById(String id){return entries.get(id);}
 public synchronized List<AppealEscalationEntry> findAll(){return Collections.unmodifiableList(new ArrayList<AppealEscalationEntry>(entries.values()));}
 public synchronized List<AppealEscalationEvent> getEvents(String id){List<AppealEscalationEvent> l=events.get(id);return l==null?Collections.<AppealEscalationEvent>emptyList():Collections.unmodifiableList(new ArrayList<AppealEscalationEvent>(l));}
 public synchronized boolean update(AppealEscalationEntry expected,AppealEscalationEntry replacement,AppealEscalationEvent event){
  if(expected==null||replacement==null||event==null||!expected.getId().equals(replacement.getId())||!expected.getId().equals(event.getEscalationId()))return false;
  AppealEscalationEntry current=entries.get(expected.getId());if(current!=expected)return false;
  entries.put(replacement.getId(),replacement);events.get(replacement.getId()).add(event);return true;
 }
}
