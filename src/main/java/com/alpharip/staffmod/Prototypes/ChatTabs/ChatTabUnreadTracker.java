package com.alpharip.staffmod.chattabs;
import java.util.*;
public final class ChatTabUnreadTracker {
    private final Map<String,Integer> counts=new HashMap<String,Integer>();
    public synchronized void markUnread(String id){
        Integer n=counts.get(id);
        counts.put(id,
        n==null?1:n+1);
    }
    public synchronized int get(String id){
        Integer n=counts.get(id);
        return n==null?0:n;
    }
    public synchronized void markRead(String id){
        counts.remove(id);
    }
    public synchronized void remove(String id){
        counts.remove(id);
    }
    public synchronized Map<String,Integer> snapshot(){
        return Collections.unmodifiableMap(new HashMap<String,
        Integer>(counts));
    }
}
