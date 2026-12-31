package com.alpharip.staffmod.Prototypes.AppealReversalRate;

import java.util.*;
public final class AppealReversalHistory {
 private final int limit;private final List<AppealReversalEvent> events=new ArrayList<AppealReversalEvent>();
 public AppealReversalHistory(int n){limit=Math.max(1,n);}
 public synchronized void add(AppealReversalEvent e){if(events.size()==limit)events.remove(0);events.add(e);}
 public synchronized List<AppealReversalEvent> snapshot(){return Collections.unmodifiableList(new ArrayList<AppealReversalEvent>(events));}
 public synchronized void clear(){events.clear();}
}