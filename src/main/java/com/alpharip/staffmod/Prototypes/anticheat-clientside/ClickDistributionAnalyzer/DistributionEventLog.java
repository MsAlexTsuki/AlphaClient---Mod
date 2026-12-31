package com.alpharip.staffmod.clickdistributionanalyzer;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Bounded synchronized process-local event log. */
public final class DistributionEventLog {private final int limit;private final List<DistributionEvent>events=new ArrayList<DistributionEvent>();public DistributionEventLog(int l){limit=Math.max(1,l);}public synchronized void add(DistributionEvent e){if(e!=null){events.add(e);while(events.size()>limit)events.remove(0);}}public synchronized List<DistributionEvent>snapshot(){return Collections.unmodifiableList(new ArrayList<DistributionEvent>(events));}public synchronized void clear(){events.clear();}}
