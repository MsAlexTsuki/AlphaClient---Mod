package com.alpharip.staffmod.Prototypes.AnniversaryFireworks;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
public final class AnniversaryEventHistory {
 private final Set<String> completed=new HashSet<String>();
 public synchronized boolean hasCelebrated(String id,LocalDate date){return id!=null&&date!=null&&completed.contains(id+"|"+date);}
 public synchronized void markCelebrated(String id,LocalDate date){if(id==null||date==null)throw new IllegalArgumentException("ID/date required");completed.add(id+"|"+date);}
 public synchronized void clear(){completed.clear();}
}
