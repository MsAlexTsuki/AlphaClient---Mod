package com.alpharip.staffmod.Prototypes.AppealEscalation;
import java.util.EnumMap;import java.util.Map;
public final class AppealEscalationSnapshot {
 private final int total;private final Map<AppealEscalationStatus,Integer> statuses;private final Map<AppealEscalationPriority,Integer> priorities;
 public AppealEscalationSnapshot(Iterable<AppealEscalationEntry> entries){
  Map<AppealEscalationStatus,Integer>s=new EnumMap<AppealEscalationStatus,Integer>(AppealEscalationStatus.class);
  Map<AppealEscalationPriority,Integer>p=new EnumMap<AppealEscalationPriority,Integer>(AppealEscalationPriority.class);int n=0;
  if(entries!=null)for(AppealEscalationEntry e:entries)if(e!=null){n++;inc(s,e.getStatus());inc(p,e.getPriority());}
  total=n;statuses=java.util.Collections.unmodifiableMap(s);priorities=java.util.Collections.unmodifiableMap(p);
 }
 private <T extends Enum<T>>void inc(Map<T,Integer>m,T k){Integer v=m.get(k);m.put(k,v==null?1:v+1);}
 public int getTotal(){return total;}public int getStatusCount(AppealEscalationStatus s){Integer n=statuses.get(s);return n==null?0:n;}
 public int getPriorityCount(AppealEscalationPriority p){Integer n=priorities.get(p);return n==null?0:n;}
 public Map<AppealEscalationStatus,Integer> getStatuses(){return statuses;}public Map<AppealEscalationPriority,Integer> getPriorities(){return priorities;}
}
