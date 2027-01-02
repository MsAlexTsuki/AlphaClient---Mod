package com.alpharip.staffmod.chattriage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
public final class TriageKillAggregator {
    private final Map<String,List<TriageKillEvent>> recent=new LinkedHashMap<String,List<TriageKillEvent>>();
    private final int windowMillis,maxEntries;
    public TriageKillAggregator(int windowMillis,int maxEntries) {
        if(windowMillis<0||maxEntries<1)throw new IllegalArgumentException("Invalid kill aggregation limits");
        this.windowMillis=windowMillis;
        this.maxEntries=maxEntries;
    }
    public synchronized TriageKillGroup add(TriageKillEvent event) {
        if(event==null)throw new IllegalArgumentException("event");
        List<TriageKillEvent> events=recent.get(event.getPlayer());
        if(events==null) {
            events=new ArrayList<TriageKillEvent>();
            recent.put(event.getPlayer(),events);
        }
        long cutoff=event.getTimestamp()-windowMillis;
        for(int i=events.size()-1;i>=0;i--)if(events.get(i).getTimestamp()<cutoff)events.remove(i);
        events.add(event);
        while(events.size()>maxEntries)events.remove(0);
        return new TriageKillGroup(event.getPlayer(),events);
    }
    public synchronized void clear() {
        recent.clear();
    }
}
