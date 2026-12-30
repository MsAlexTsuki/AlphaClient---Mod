package com.alpharip.staffmod.Prototypes.DailyMissions;
import java.util.*;
public final class MissionEventLog {
 private final int limit; private final Deque<MissionEvent> events=new ArrayDeque<MissionEvent>();
 public MissionEventLog(int limit){if(limit<1)throw new IllegalArgumentException("limit");this.limit=limit;}
 public synchronized void add(MissionEvent e){if(e==null)return;events.addFirst(e);while(events.size()>limit)events.removeLast();}
 public synchronized List<MissionEvent> snapshot(){return Collections.unmodifiableList(new ArrayList<MissionEvent>(events));}
 public synchronized void clear(){events.clear();}
}