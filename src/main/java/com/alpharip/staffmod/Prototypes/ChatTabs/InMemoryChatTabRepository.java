package com.alpharip.staffmod.chattabs;
import java.util.*;
public final class InMemoryChatTabRepository implements ChatTabRepository {
    private final Map<String,ChatTab> map=new LinkedHashMap<String,ChatTab>();
    public synchronized boolean put(ChatTab t){
        if(t==null)return false;
        map.put(t.getId(),
        t);
        return true;
    }
    public synchronized ChatTab get(String id){
        return map.get(id);
    }
    public synchronized boolean remove(String id){
        return map.remove(id)!=null;
    }
    public synchronized List<ChatTab> snapshot(){
        return Collections.unmodifiableList(new ArrayList<ChatTab>(map.values()));
    }
}
