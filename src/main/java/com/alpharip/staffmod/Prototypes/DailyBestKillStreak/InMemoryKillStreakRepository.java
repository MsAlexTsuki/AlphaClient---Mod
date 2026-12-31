package com.alpharip.staffmod.prototypes.dailybestkillstreak;
import java.time.LocalDate;import java.util.ArrayList;import java.util.Collections;import java.util.LinkedHashMap;import java.util.List;import java.util.Map;
/** Synchronized process-local repository. */
public final class InMemoryKillStreakRepository implements KillStreakRepository {
 private final Map<String,DailyKillStreak> values=new LinkedHashMap<String,DailyKillStreak>();
 private String key(String id,LocalDate date){return id+"|"+date;}
 public synchronized DailyKillStreak find(String id,LocalDate date){return values.get(key(id,date));}
 public synchronized boolean save(DailyKillStreak value){if(value==null)return false;values.put(key(value.getSubjectId(),value.getDate()),value);return true;}
 public synchronized List<DailyKillStreak> findBySubject(String id){List<DailyKillStreak> out=new ArrayList<DailyKillStreak>();for(DailyKillStreak d:values.values())if(d.getSubjectId().equals(id))out.add(d);return Collections.unmodifiableList(out);}
 public synchronized List<DailyKillStreak> findAll(){return Collections.unmodifiableList(new ArrayList<DailyKillStreak>(values.values()));}
 public synchronized boolean remove(String id,LocalDate date){return values.remove(key(id,date))!=null;}
 public synchronized void clear(){values.clear();}
}
