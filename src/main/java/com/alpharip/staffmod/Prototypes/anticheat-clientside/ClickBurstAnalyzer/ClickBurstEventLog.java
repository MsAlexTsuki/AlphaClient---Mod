package com.alpharip.staffmod.clickburstanalyzer;

import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Bounded synchronized local diagnostics log. */
public final class ClickBurstEventLog {
 private final int limit; private final List<ClickBurstEvent> events=new ArrayList<ClickBurstEvent>();
 public ClickBurstEventLog(int limit){this.limit=Math.max(1,limit);}
 public synchronized void add(ClickBurstEvent e){if(e!=null){events.add(e);while(events.size()>limit)events.remove(0);}}
 public synchronized List<ClickBurstEvent> snapshot(){return Collections.unmodifiableList(new ArrayList<ClickBurstEvent>(events));}
 public synchronized void clear(){events.clear();}
}
