package com.alpharip.staffmod.Prototypes.DailyMissions;
import java.util.*;
public final class InMemoryMissionHistory implements MissionHistory {
 private final int limit; private final Deque<MissionRecord> records=new ArrayDeque<MissionRecord>();
 public InMemoryMissionHistory(int limit){if(limit<1)throw new IllegalArgumentException("limit");this.limit=limit;}
 public synchronized void append(MissionRecord r){if(r==null)return;records.addFirst(r);while(records.size()>limit)records.removeLast();}
 public synchronized List<MissionRecord> snapshot(){return Collections.unmodifiableList(new ArrayList<MissionRecord>(records));}
 public synchronized void clear(){records.clear();}
}