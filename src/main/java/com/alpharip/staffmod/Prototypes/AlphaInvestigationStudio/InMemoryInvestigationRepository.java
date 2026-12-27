package com.alpharip.staffmod.Prototypes.AlphaInvestigationStudio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/** Process-local repository; no disk or remote persistence. */
public final class InMemoryInvestigationRepository implements InvestigationRepository {
 private final Map<String,InvestigationCase> cases=new LinkedHashMap<String,InvestigationCase>();
 public synchronized void save(InvestigationCase item){if(item==null)throw new IllegalArgumentException("case required");cases.put(item.getId(),item);}
 public synchronized InvestigationCase find(String id){return cases.get(id);}
 public synchronized List<InvestigationCase> findAll(){return Collections.unmodifiableList(new ArrayList<InvestigationCase>(cases.values()));}
 public synchronized boolean delete(String id){return cases.remove(id)!=null;}
}
