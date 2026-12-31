package com.alpharip.staffmod.aimsmoothnessanalyzer; import java.util.*;
public final class AimSmoothnessEventHistory {private final int limit;private final List<AimSmoothnessEvent> events=new ArrayList<AimSmoothnessEvent>();
 public AimSmoothnessEventHistory(int l){limit=Math.max(1,l);}public synchronized void add(AimSmoothnessEvent e){if(e!=null){events.add(e);while(events.size()>limit)events.remove(0);}}
 public synchronized List<AimSmoothnessEvent> snapshot(){return Collections.unmodifiableList(new ArrayList<AimSmoothnessEvent>(events));}public synchronized void clear(){events.clear();}}