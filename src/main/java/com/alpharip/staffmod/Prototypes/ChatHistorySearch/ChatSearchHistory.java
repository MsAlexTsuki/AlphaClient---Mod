package com.alpharip.staffmod.chathistorysearch;
import java.util.*;
/** Bounded recent-query history, returned newest first. */
public final class ChatSearchHistory  {
    private final Deque<String> values=new ArrayDeque<String>();
    private final int capacity;
    public ChatSearchHistory(int c) {
        if(c<1)throw new IllegalArgumentException();
        capacity=c;
    }
    public synchronized void add(String q) {
        if(q==null||q.trim().isEmpty())return;
        q=q.trim();
        if(!values.isEmpty()&&values.peekLast().equals(q))return;
        values.addLast(q);
        while(values.size()>capacity)values.removeFirst();
    }
    public synchronized List<String> newestFirst() {
        List<String> v=new ArrayList<String>(values);
        Collections.reverse(v);
        return Collections.unmodifiableList(v);
    }
}
