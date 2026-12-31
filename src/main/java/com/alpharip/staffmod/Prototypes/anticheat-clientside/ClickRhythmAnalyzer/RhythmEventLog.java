package com.alpharip.staffmod.clickrhythmanalyzer;
import java.util.*;
/** Bounded synchronized newest-first process-local diagnostic log. */
public final class RhythmEventLog {
 private final int limit;private final List<RhythmEvent> events=new ArrayList<RhythmEvent>();public RhythmEventLog(int limit){this.limit=Math.max(1,Math.min(10000,limit));}
 public synchronized void add(RhythmEvent e){if(e==null)return;events.add(0,e);while(events.size()>limit)events.remove(events.size()-1);}
 public synchronized List<RhythmEvent> snapshot(){return Collections.unmodifiableList(new ArrayList<RhythmEvent>(events));}public synchronized void clear(){events.clear();}
}
