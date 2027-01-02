package com.alpharip.staffmod.chattabs;
import java.util.*;
public final class InMemoryChatTabMessageRepository implements ChatTabMessageRepository {
    private final Map<String,Deque<ChatTabMessage>> map=new LinkedHashMap<String,Deque<ChatTabMessage>>();
    public synchronized void append(String id,
    ChatTabMessage m,
    int cap){
        if(id==null||m==null||cap<1)throw new IllegalArgumentException("Invalid append");
        Deque<ChatTabMessage> q=map.get(id);
        if(q==null){
            q=new ArrayDeque<ChatTabMessage>();
            map.put(id,
            q);
        }
        q.addLast(m);
        while(q.size()>cap)q.removeFirst();
    }
    public synchronized List<ChatTabMessage> get(String id){
        Deque<ChatTabMessage> q=map.get(id);
        return Collections.unmodifiableList(q==null?new ArrayList<ChatTabMessage>():new ArrayList<ChatTabMessage>(q));
    }
    public synchronized void clear(String id){
        map.remove(id);
    }
}
