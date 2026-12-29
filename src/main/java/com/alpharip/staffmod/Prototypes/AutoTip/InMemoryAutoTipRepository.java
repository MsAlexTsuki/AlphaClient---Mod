package com.alpharip.staffmod.autotip;

import java.util.*;
public final class InMemoryAutoTipRepository implements AutoTipRepository {
 private final Map<String,AutoTipRule> rules=new LinkedHashMap<String,AutoTipRule>();
 public synchronized AutoTipRule find(String id){return rules.get(id);}
 public synchronized List<AutoTipRule> list(){return Collections.unmodifiableList(new ArrayList<AutoTipRule>(rules.values()));}
 public synchronized void save(AutoTipRule r){rules.put(r.getId(),r);}
 public synchronized boolean remove(String id){return rules.remove(id)!=null;}
}
