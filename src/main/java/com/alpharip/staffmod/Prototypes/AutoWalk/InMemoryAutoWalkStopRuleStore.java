package com.alpharip.staffmod.autowalk;

import java.util.*; public final class InMemoryAutoWalkStopRuleStore implements AutoWalkStopRuleStore {
 private final Map<String,AutoWalkStopRule> rules=new LinkedHashMap<String,AutoWalkStopRule>();
 public synchronized AutoWalkStopRule find(String id){return rules.get(id);} public synchronized List<AutoWalkStopRule> list(){return Collections.unmodifiableList(new ArrayList<AutoWalkStopRule>(rules.values()));}
 public synchronized void save(AutoWalkStopRule r){rules.put(r.getId(),r);} public synchronized boolean remove(String id){return rules.remove(id)!=null;}
}
