package com.alpharip.staffmod.clickdistributionanalyzer;

import java.util.ArrayList;import java.util.Collections;import java.util.List;
/** Newest-first bounded process-local history. */
public final class InMemoryDistributionHistory implements DistributionHistory {private final int limit;private final List<DistributionHistoryEntry>items=new ArrayList<DistributionHistoryEntry>();public InMemoryDistributionHistory(int l){limit=Math.max(1,l);}public synchronized void add(DistributionHistoryEntry e){if(e!=null){items.add(0,e);while(items.size()>limit)items.remove(items.size()-1);}}public synchronized List<DistributionHistoryEntry>list(){return Collections.unmodifiableList(new ArrayList<DistributionHistoryEntry>(items));}public synchronized void clear(){items.clear();}}
