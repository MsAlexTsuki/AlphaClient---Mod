package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/** Stores and returns events in chronological order per investigation. */
public final class InvestigationTimelineService {
 private final Map<String,List<InvestigationEvent>> events=new LinkedHashMap<String,List<InvestigationEvent>>();
 public synchronized void add(InvestigationEvent event){if(event==null)throw new IllegalArgumentException("event required");List<InvestigationEvent> list=events.get(event.getInvestigationId());if(list==null){list=new ArrayList<InvestigationEvent>();events.put(event.getInvestigationId(),list);}for(InvestigationEvent old:list)if(old.getId().equals(event.getId()))throw new IllegalArgumentException("duplicate event id");list.add(event);}
 public synchronized List<InvestigationEvent> getTimeline(String id){List<InvestigationEvent> list=events.get(id);if(list==null)return Collections.emptyList();List<InvestigationEvent> copy=new ArrayList<InvestigationEvent>(list);Collections.sort(copy,new Comparator<InvestigationEvent>(){public int compare(InvestigationEvent a,InvestigationEvent b){return Long.compare(a.getTimestampMillis(),b.getTimestampMillis());}});return Collections.unmodifiableList(copy);}
 public synchronized boolean remove(String caseId,String eventId){List<InvestigationEvent> list=events.get(caseId);if(list==null)return false;for(int i=0;i<list.size();i++)if(list.get(i).getId().equals(eventId)){list.remove(i);return true;}return false;}
}
