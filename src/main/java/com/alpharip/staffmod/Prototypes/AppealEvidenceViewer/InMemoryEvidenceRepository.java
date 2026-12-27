package com.alpharip.staffmod.Prototypes.AppealEvidenceViewer;
import java.util.*;
/** Synchronized process-local metadata repository; no evidence files are stored here. */
public final class InMemoryEvidenceRepository implements EvidenceRepository {
 private final Map<String,EvidenceItem> items=new LinkedHashMap<String,EvidenceItem>();
 private final Map<String,List<EvidenceEvent>> history=new HashMap<String,List<EvidenceEvent>>();
 public synchronized boolean add(EvidenceItem item,EvidenceEvent event){
  if(item==null||event==null||items.containsKey(item.getId())||!item.getId().equals(event.getEvidenceId()))return false;
  items.put(item.getId(),item);List<EvidenceEvent> list=new ArrayList<EvidenceEvent>();list.add(event);history.put(item.getId(),list);return true;
 }
 public synchronized EvidenceItem find(String id){return items.get(id);}
 public synchronized List<EvidenceItem> findAll(){return Collections.unmodifiableList(new ArrayList<EvidenceItem>(items.values()));}
 public synchronized List<EvidenceEvent> events(String id){List<EvidenceEvent> l=history.get(id);return l==null?Collections.<EvidenceEvent>emptyList():Collections.unmodifiableList(new ArrayList<EvidenceEvent>(l));}
 public synchronized boolean update(EvidenceItem expected,EvidenceItem replacement,EvidenceEvent event){
  if(expected==null||replacement==null||event==null||!expected.getId().equals(replacement.getId())||!expected.getId().equals(event.getEvidenceId()))return false;
  if(items.get(expected.getId())!=expected)return false;items.put(replacement.getId(),replacement);history.get(replacement.getId()).add(event);return true;
 }
}
