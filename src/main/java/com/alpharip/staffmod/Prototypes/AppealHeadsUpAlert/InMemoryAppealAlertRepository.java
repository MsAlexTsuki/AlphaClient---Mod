package com.alpharip.staffmod.Prototypes.AppealHeadsUpAlert;
import java.util.*;
/** Synchronized, process-local alert and read-state storage. */
public final class InMemoryAppealAlertRepository implements AppealAlertRepository {
 private final LinkedHashMap<String,AppealAlert> alerts=new LinkedHashMap<String,AppealAlert>();private final Map<String,AppealAlertStatus> states=new HashMap<String,AppealAlertStatus>();
 public synchronized boolean put(AppealAlert a){if(a==null)throw new IllegalArgumentException("alert required");boolean fresh=!alerts.containsKey(a.getId());alerts.put(a.getId(),a);if(fresh)states.put(a.getId(),AppealAlertStatus.UNSEEN);return fresh;}
 public synchronized AppealAlert get(String id){return alerts.get(id);}public synchronized List<AppealAlert> all(){return Collections.unmodifiableList(new ArrayList<AppealAlert>(alerts.values()));}
 public synchronized AppealAlertStatus getStatus(String id){return states.get(id);}public synchronized boolean setStatus(String id,AppealAlertStatus s){if(!alerts.containsKey(id)||s==null)return false;states.put(id,s);return true;}
 public synchronized void remove(String id){alerts.remove(id);states.remove(id);}public synchronized void clear(){alerts.clear();states.clear();}public synchronized int size(){return alerts.size();}
 public synchronized void trimOldest(int maximum){while(alerts.size()>maximum){String first=alerts.keySet().iterator().next();remove(first);}}
}
