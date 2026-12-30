package com.alpharip.staffmod.clickintervalanalyzer;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class ClickIntervalEventLog {
 private final int limit;private final List<ClickIntervalEvent> events=new ArrayList<ClickIntervalEvent>();
 public ClickIntervalEventLog(int limit){this.limit=Math.max(1,limit);}
 public synchronized void add(ClickIntervalEvent event){if(event==null)return;events.add(0,event);while(events.size()>limit)events.remove(events.size()-1);}
 public synchronized List<ClickIntervalEvent> snapshot(){return Collections.unmodifiableList(new ArrayList<ClickIntervalEvent>(events));}
 public synchronized void clear(){events.clear();}
}