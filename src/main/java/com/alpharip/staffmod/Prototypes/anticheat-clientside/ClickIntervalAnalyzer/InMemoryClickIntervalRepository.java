package com.alpharip.staffmod.clickintervalanalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.LinkedHashMap;import java.util.List;import java.util.Map;
public final class InMemoryClickIntervalRepository implements ClickIntervalRepository {
 private final Map<String,ClickIntervalSession> sessions=new LinkedHashMap<String,ClickIntervalSession>();
 public synchronized boolean save(ClickIntervalSession session){if(session==null||session.getId()==null||session.getId().trim().isEmpty()||sessions.containsKey(session.getId()))return false;sessions.put(session.getId(),session);return true;}
 public synchronized ClickIntervalSession find(String id){return sessions.get(id);}
 public synchronized List<ClickIntervalSession> list(){return Collections.unmodifiableList(new ArrayList<ClickIntervalSession>(sessions.values()));}
 public synchronized boolean remove(String id){return sessions.remove(id)!=null;}public synchronized void clear(){sessions.clear();}
}