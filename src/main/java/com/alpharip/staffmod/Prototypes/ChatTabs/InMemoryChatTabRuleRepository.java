package com.alpharip.staffmod.chattabs;
import java.util.*;
public final class InMemoryChatTabRuleRepository implements ChatTabRuleRepository {
    private final Map<String,ChatTabRoutingRule> map=new LinkedHashMap<String,ChatTabRoutingRule>();
    public synchronized boolean put(ChatTabRoutingRule r){
        if(r==null)return false;
        map.put(r.getId(),
        r);
        return true;
    }
    public synchronized boolean remove(String id){
        return map.remove(id)!=null;
    }
    public synchronized List<ChatTabRoutingRule> snapshot(){
        return Collections.unmodifiableList(new ArrayList<ChatTabRoutingRule>(map.values()));
    }
}
