package com.alpharip.staffmod.Prototypes.AppealReopen;
import java.util.*;public final class AppealReopenSummary {private final Map<AppealReopenStatus,Integer> counts;
 public AppealReopenSummary(Iterable<AppealReopenCase> items){EnumMap<AppealReopenStatus,Integer> m=new EnumMap<AppealReopenStatus,Integer>(AppealReopenStatus.class);for(AppealReopenStatus s:AppealReopenStatus.values())m.put(s,0);for(AppealReopenCase x:items)m.put(x.getStatus(),m.get(x.getStatus())+1);counts=Collections.unmodifiableMap(m);}
 public Map<AppealReopenStatus,Integer> getCounts(){return counts;}public int getTotal(){int n=0;for(Integer v:counts.values())n+=v;return n;}}
