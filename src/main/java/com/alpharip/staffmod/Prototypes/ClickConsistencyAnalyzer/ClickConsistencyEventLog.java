package com.alpharip.staffmod.clickconsistencianalyzer;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Bounded synchronized in-memory diagnostic log. */
public final class ClickConsistencyEventLog {
 private final int limit;private final List<ClickConsistencyEvent>events=new ArrayList<ClickConsistencyEvent>();
 public ClickConsistencyEventLog(int limit){this.limit=Math.max(1,limit);}
 public synchronized void add(ClickConsistencyEvent e){if(e!=null){events.add(e);while(events.size()>limit)events.remove(0);}}
 public synchronized List<ClickConsistencyEvent>snapshot(){return Collections.unmodifiableList(new ArrayList<ClickConsistencyEvent>(events));}
 public synchronized void clear(){events.clear();}
}
