package com.alpharip.staffmod.Prototypes.AppealHeadsUpAlert;
import java.util.*;
/** Bounded append-only-in-process history of alert lifecycle events. */
public final class AppealAlertHistory {
 private final int limit;private final List<AppealAlertEvent> events=new ArrayList<AppealAlertEvent>();
 public AppealAlertHistory(int limit){if(limit<1)throw new IllegalArgumentException("limit must be positive");this.limit=limit;}
 public synchronized void add(AppealAlertEvent e){if(e==null)throw new IllegalArgumentException("event required");events.add(e);while(events.size()>limit)events.remove(0);}
 public synchronized List<AppealAlertEvent> snapshot(){return Collections.unmodifiableList(new ArrayList<AppealAlertEvent>(events));}
 public synchronized int size(){return events.size();}public synchronized void clear(){events.clear();}
}
