package com.alpharip.staffmod.Prototypes.DailyMissions;
import java.util.*;
public final class InMemoryMissionRepository implements MissionRepository {
 private final Map<String,MissionDefinition> definitions=new LinkedHashMap<String,MissionDefinition>();
 private final Map<MissionProgressKey,MissionProgress> progress=new LinkedHashMap<MissionProgressKey,MissionProgress>();
 public synchronized boolean saveDefinition(MissionDefinition d){if(d==null)return false;definitions.put(d.getId(),d);return true;}
 public synchronized MissionDefinition findDefinition(String id){return definitions.get(id);}
 public synchronized List<MissionDefinition> definitions(){return Collections.unmodifiableList(new ArrayList<MissionDefinition>(definitions.values()));}
 public synchronized MissionProgress findProgress(String id,String day){return progress.get(new MissionProgressKey(id,day));}
 public synchronized void saveProgress(MissionProgress p){if(p!=null)progress.put(new MissionProgressKey(p.getMissionId(),p.getDayKey()),p);}
 public synchronized List<MissionProgress> progressForDay(String day){List<MissionProgress> out=new ArrayList<MissionProgress>();for(MissionProgress p:progress.values())if(p.getDayKey().equals(day))out.add(p);return Collections.unmodifiableList(out);}
 public synchronized void clearProgressForDay(String day){Iterator<MissionProgressKey> it=progress.keySet().iterator();while(it.hasNext())if(it.next().getDayKey().equals(day))it.remove();}
}