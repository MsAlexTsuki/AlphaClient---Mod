package com.alpharip.staffmod.chatwordfilter;
import java.util.ArrayList; import java.util.Collections; import java.util.LinkedHashMap; import java.util.List; import java.util.Map;
public final class InMemoryWordFilterRepository implements WordFilterRepository {
    private final Map<String,WordFilterRule> rules=new LinkedHashMap<String,WordFilterRule>();
    public synchronized boolean add(WordFilterRule r){if(r==null||rules.containsKey(r.getId()))return false;rules.put(r.getId(),r);return true;}
    public synchronized WordFilterRule get(String id){return rules.get(id);}
    public synchronized boolean remove(String id){return rules.remove(id)!=null;}
    public synchronized List<WordFilterRule> getAll(){return Collections.unmodifiableList(new ArrayList<WordFilterRule>(rules.values()));}
    public synchronized void clear(){rules.clear();} public synchronized int size(){return rules.size();}
}