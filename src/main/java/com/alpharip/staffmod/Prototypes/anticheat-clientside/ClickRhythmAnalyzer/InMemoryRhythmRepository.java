package com.alpharip.staffmod.clickrhythmanalyzer;
import java.util.*;
/** Synchronized insertion-ordered process-local repository. */
public final class InMemoryRhythmRepository implements RhythmRepository {
 private final Map<String,RhythmAnalysis> values=new LinkedHashMap<String,RhythmAnalysis>();
 public synchronized boolean save(RhythmAnalysis a){if(a==null||a.getSessionId()==null||values.containsKey(a.getSessionId()))return false;values.put(a.getSessionId(),a);return true;}
 public synchronized RhythmAnalysis find(String id){return values.get(id);} public synchronized List<RhythmAnalysis> list(){return Collections.unmodifiableList(new ArrayList<RhythmAnalysis>(values.values()));}
 public synchronized boolean remove(String id){return values.remove(id)!=null;} public synchronized void clear(){values.clear();}
}
