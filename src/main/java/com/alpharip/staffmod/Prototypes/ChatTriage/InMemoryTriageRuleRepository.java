package com.alpharip.staffmod.chattriage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
public final class InMemoryTriageRuleRepository implements TriageRuleRepository {
    private final Map<String,TriageRule> rules=new LinkedHashMap<String,TriageRule>();
    @Override public synchronized boolean add(TriageRule rule) {
        if(rule==null||rules.containsKey(rule.getId()))return false;
        rules.put(rule.getId(),rule);
        return true;
    }
    @Override public synchronized boolean remove(String id) {
        return rules.remove(id)!=null;
    }
    @Override public synchronized TriageRule find(String id) {
        return rules.get(id);
    }
    @Override public synchronized List<TriageRule> snapshot() {
        return new ArrayList<TriageRule>(rules.values());
    }
}
