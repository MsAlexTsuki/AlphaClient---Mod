package com.alpharip.staffmod.chathistorysearch;
import java.util.*;
/** Compatibility facade preserving the original bounded add/search/getAll behavior. */
public class ChatHistorySearch  {
    private final Deque<String> lines=new ArrayDeque<String>();
    private int capacity=5000;
    public synchronized void setCapacity(int n) {
        if(n<1)throw new IllegalArgumentException();
        capacity=n;
        trim();
    }
    public synchronized void add(String line) {
        if(line!=null) {
            lines.addLast(line);
            trim();
        }
    }
    public synchronized List<String> search(String q) {
        if(q==null||q.trim().isEmpty())return Collections.emptyList();
        String n=q.toLowerCase(Locale.ROOT);
        List<String> out=new ArrayList<String>();
        for(String line:lines)if(line.toLowerCase(Locale.ROOT).contains(n))out.add(line);
        return Collections.unmodifiableList(out);
    }
    public synchronized List<String> getAll() {
        return Collections.unmodifiableList(new ArrayList<String>(lines));
    }
    public synchronized int getCapacity() {
        return capacity;
    }
    public synchronized int size() {
        return lines.size();
    }
    private void trim() {
        while(lines.size()>capacity)lines.removeFirst();
    }
}
