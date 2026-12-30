package com.alpharip.staffmod.clickdistributionanalyzer;

import java.util.ArrayList;import java.util.Collections;import java.util.LinkedHashMap;import java.util.List;import java.util.Map;
/** Synchronized insertion-ordered process-local repository. */
public final class InMemoryDistributionRepository implements DistributionRepository {private final Map<String,ClickDistributionDataset>data=new LinkedHashMap<String,ClickDistributionDataset>();public synchronized boolean save(ClickDistributionDataset d){if(d==null||d.getId().length()==0||data.containsKey(d.getId()))return false;data.put(d.getId(),d);return true;}public synchronized ClickDistributionDataset find(String id){return data.get(id);}public synchronized List<ClickDistributionDataset>list(){return Collections.unmodifiableList(new ArrayList<ClickDistributionDataset>(data.values()));}public synchronized boolean remove(String id){return data.remove(id)!=null;}public synchronized void clear(){data.clear();}}
